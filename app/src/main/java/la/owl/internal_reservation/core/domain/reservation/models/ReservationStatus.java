package la.owl.internal_reservation.core.domain.reservation.models;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/**
 * 예약 상태
 */
public enum ReservationStatus {
  /**
   * 예약 승인 대기중
   */
  PENDING,
  /**
   * 예약 승인됨
   */
  CONFIRMED,
  /**
   * 예약 거절
   */
  REJECTED,
  /**
   * 예약자 본인이 취소
   */
  CANCELLED,
  /**
   * 반납 완료
   */
  RETURNED,
  /**
   * 예약하고 안 옴
   */
  NO_SHOW;

  private static final Set<ReservationStatus> SCHEDULE_BLOCKING = EnumSet.of(
      PENDING,
      CONFIRMED
  );

  /**
   * 동일 자원 일정을 막는 예약 상태 목록
   */
  public static Set<ReservationStatus> scheduleBlockingStatuses() {
    return Collections.unmodifiableSet(SCHEDULE_BLOCKING);
  }

  /**
   * 동일 자원 일정 충돌 검사 대상인지 여부
   */
  public static boolean isScheduleBlocking(ReservationStatus status) {
    return SCHEDULE_BLOCKING.contains(status);
  }

  /**
   * 예약 취소 가능한 상태인지 여부
   */
  public static boolean isCancelable(ReservationStatus status) {
    return SCHEDULE_BLOCKING.contains(status);
  }

  /**
   * 관리자 상태 변경 가능한 상태인지 여부
   */
  public static boolean isAdminStatusUpdateAllowed(
      ReservationStatus from,
      ReservationStatus to
  ) {
    if (from == to) {
      return false;
    }
    if (to == PENDING) {
      return false;
    }

    return switch (from) {
      case PENDING -> EnumSet.of(
          CONFIRMED,
          REJECTED,
          CANCELLED
      ).contains(to);

      case CONFIRMED -> EnumSet.of(
          REJECTED,
          CANCELLED,
          RETURNED,
          NO_SHOW
      ).contains(to);

      default -> false;
    };
  }
}