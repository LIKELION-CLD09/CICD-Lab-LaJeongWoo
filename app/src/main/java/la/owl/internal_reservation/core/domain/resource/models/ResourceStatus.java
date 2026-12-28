package la.owl.internal_reservation.core.domain.resource.models;

/**
 * 자원 사용 상태
 */
public enum ResourceStatus {
  /**
   * 사용 가능
   */
  AVAILABLE,
  /**
   * 정비중
   */
  MAINTENANCE,
  /**
   * 사용 불가
   */
  UNAVAILABLE;

  /**
   * 사용 불가인지 확인
   */
  public static boolean isUnavailable(ResourceStatus status) {
    return !status.equals(AVAILABLE);
  }
}