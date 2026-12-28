package la.owl.internal_reservation.api.reservation.create;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.querydsl.jpa.impl.JPAQueryFactory;

import la.owl.internal_reservation.core.domain.reservation.ReservationExceptions;
import la.owl.internal_reservation.core.domain.reservation.models.QReservation;
import la.owl.internal_reservation.core.domain.reservation.models.Reservation;
import la.owl.internal_reservation.core.domain.reservation.models.ReservationStatus;
import la.owl.internal_reservation.core.domain.resource.ResourceExceptions;
import la.owl.internal_reservation.core.domain.resource.models.Resource;
import la.owl.internal_reservation.core.domain.resource.models.ResourceStatus;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ReservationCreateValidator {
  private final ReservationCreateValidatorHelper helper;

  /**
   * 예약 신청 유효성 검사
   */
  public void validateOrThrow(
      LocalDateTime startAt,
      LocalDateTime endAt,
      Resource resource
  ) {
    LocalDateTime now = LocalDateTime.now();

    // 시간 단위만 허용됨 (분, 초는 0 이어야함)
    if (
      !Reservation.isTimeUnitValid(
          startAt,
          endAt
      )
    ) {
      throw new ReservationExceptions.TimeNotValidException(
          "시간 단위만 허용됨 (분, 초는 0 이어야함)"
      );
    }

    // 과거 시각으로 신청 차단
    if (Reservation.isPastTime(startAt, now)) {
      throw new ReservationExceptions.TimeNotValidException(
          "과거 시각으로 신청 불가"
      );
    }

    // 역전 시각 차단
    if (
      Reservation.isReverseTime(
          startAt,
          endAt
      )
    ) {
      throw new ReservationExceptions.TimeNotValidException(
          "시작 시각이 종료 시각보다 늦거나 같으면 신청 불가"
      );
    }

    // 삭제(비활성화) 자원 차단 — BaseEntity @SQLRestriction 외 명시 가드
    if (resource.getDeletedAt() != null) {
      throw new ResourceExceptions.ResourceNotFoundException();
    }

    // 사용 불가 차단
    if (ResourceStatus.isUnavailable(resource.getStatus())) {
      throw new ResourceExceptions.UnavailableException();
    }

    // 동일 자원의 겹치는 시간대 차단 (PENDING, CONFIRMED만 충돌 검사 대상)
    if (
      helper.existsScheduleConflict(
          resource.getId(),
          startAt,
          endAt
      )
    ) {
      throw new ReservationExceptions.TimeNotValidException(
          "동일 자원의 겹치는 시간대 예약 불가"
      );
    }
  }
}

@Repository
@RequiredArgsConstructor
class ReservationCreateValidatorHelper {
  private final JPAQueryFactory queryFactory;

  private final QReservation qReservation = QReservation.reservation;

  /**
   * half-open [start, end) 겹침 체크
   * 
   * newEnd > startAt AND newStart < endAt
   */
  public boolean existsScheduleConflict(
      UUID resourceId,
      LocalDateTime newStartAt,
      LocalDateTime newEndAt
  ) {
    Set<ReservationStatus> blockingStatuses = //
        ReservationStatus.scheduleBlockingStatuses();

    Integer found = queryFactory
        .selectOne()
        .from(qReservation)
        .where(
            qReservation.resource.id.eq(resourceId),
            qReservation.status.in(blockingStatuses),
            qReservation.startAt.lt(newEndAt),
            qReservation.endAt.gt(newStartAt)
        )
        .fetchFirst();

    return found != null;
  }
}