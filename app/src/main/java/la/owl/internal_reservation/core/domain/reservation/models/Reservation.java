package la.owl.internal_reservation.core.domain.reservation.models;

import java.time.LocalDateTime;
import java.util.UUID;

import org.jspecify.annotations.Nullable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import la.owl.internal_reservation.core.domain.base.BaseEntity;
import la.owl.internal_reservation.core.domain.member.models.Member;
import la.owl.internal_reservation.core.domain.resource.models.Resource;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "reservation")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Reservation extends BaseEntity {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(
      name = "reservator_id",
      nullable = false
  )
  private Member reservator;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(
      name = "resource_id",
      nullable = false
  )
  private Resource resource;

  /**
   * 예약 시작 시간
   */
  @Column(
      name = "start_at",
      nullable = false
  )
  private LocalDateTime startAt;

  /**
   * 예약 종료 시간
   */
  @Column(
      name = "end_at",
      nullable = false
  )
  private LocalDateTime endAt;

  /**
   * 예약 목적
   */
  @Column(
      name = "purpose",
      nullable = false,
      columnDefinition = "TEXT"
  )
  private String purpose;

  /**
   * 예약 상태
   */
  @Enumerated(EnumType.STRING)
  @Column(
      name = "status",
      nullable = false
  )
  private ReservationStatus status;

  /**
   * 예약 거절 이유
   */
  @Column(
      name = "rejection_reason",
      columnDefinition = "TEXT"
  )
  @Nullable
  private String rejectionReason;

  /**
   * 예약 처리 담당자
   */
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "processed_by_id")
  @Nullable
  private Member processedBy;

  /**
   * 예약 생성
   */
  public static Reservation create(
      Member reservator,
      Resource resource,
      LocalDateTime startAt,
      LocalDateTime endAt,
      String purpose
  ) {
    Reservation reservation = new Reservation();
    reservation.setReservator(reservator);
    reservation.setResource(resource);
    reservation.setStartAt(startAt);
    reservation.setEndAt(endAt);
    reservation.setPurpose(purpose);
    reservation.setStatus(
        resource.isRoom()
            ? ReservationStatus.PENDING
            : ReservationStatus.CONFIRMED
    );
    reservation.setRejectionReason(null);
    reservation.setProcessedBy(null);

    return reservation;
  }

  /**
   * 예약자 본인 취소
   */
  public void cancelByReservator() {
    setStatus(ReservationStatus.CANCELLED);
  }

  /**
   * 관리자 예약 상태 변경
   */
  public void updateStatusByAdmin(
      Member admin,
      ReservationStatus status,
      String rejectionReason
  ) {
    setStatus(status);
    setRejectionReason(rejectionReason);
    setProcessedBy(admin);
  }

  /**
   * 예약자 본인 여부
   */
  public boolean isOwner(UUID memberId) {
    return reservator.getId().equals(memberId);
  }

  /**
   * 예약 취소 가능한 상태인지 여부
   */
  public boolean isCancelable() {
    return ReservationStatus.isCancelable(status);
  }

  /**
   * 이용 시작 전인지 여부 (now < startAt)
   */
  public boolean isBeforeStart(LocalDateTime now) {
    return now.isBefore(startAt);
  }

  /**
   * 과거 시각으로 신청 여부 확인
   */
  public static boolean isPastTime(
      LocalDateTime newStartAt,
      LocalDateTime now
  ) {
    return newStartAt.isBefore(now);
  }

  /**
   * 역전 시각 여부 확인
   */
  public static boolean isReverseTime(
      LocalDateTime newStartAt,
      LocalDateTime newEndAt
  ) {
    return !newStartAt.isBefore(newEndAt);
  }

  /**
   * 시간 단위 유효성 확인 (분, 초는 0 이어야함)
   */
  public static boolean isTimeUnitValid(
      LocalDateTime newStartAt,
      LocalDateTime newEndAt
  ) {
    boolean isStartMinuteValid = newStartAt.getMinute() == 0;
    boolean isEndMinuteValid = newEndAt.getMinute() == 0;
    boolean isStartSecondValid = newStartAt.getSecond() == 0;
    boolean isEndSecondValid = newEndAt.getSecond() == 0;

    return isStartMinuteValid
        && isEndMinuteValid
        && isStartSecondValid
        && isEndSecondValid;
  }

  /**
   * 예약 일시 충돌 확인
   * 
   * 종료 시간은 점유하지 않음.
   * 
   * Case 1) 10:00~11:00 후, 11:00~12:00 예약 시간대 허용.
   * 
   * Case 2) 10:00~11:00 후, 09:00~10:00 예약 시간대 허용.
   * 
   * Case 3) 10:00~11:00 후, 09:00~11:00 예약 시간대 충돌.
   * 
   * Case 4) 10:00~11:00 후, 10:00~12:00 예약 시간대 충돌.
   */
  public boolean isTimeConflict(
      LocalDateTime newStartAt,
      LocalDateTime newEndAt
  ) {
    // 새 예약의 종료 시간이 기존 예약의 시작 시간 이후인 경우
    boolean isOverlapEnd = newEndAt.isAfter(this.getStartAt());

    // 새 예약의 시작 시간이 기존 예약의 종료 시간 이전인 경우
    boolean isOverlapStart = newStartAt.isBefore(this.getEndAt());

    return isOverlapEnd && isOverlapStart;
  }

  /**
   * 예약자 이름
   */
  public String getReservatorName() {
    return reservator.getMemberName();
  }
}