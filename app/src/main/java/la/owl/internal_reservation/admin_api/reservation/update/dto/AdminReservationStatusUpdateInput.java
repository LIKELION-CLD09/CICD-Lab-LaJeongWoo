package la.owl.internal_reservation.admin_api.reservation.update.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import la.owl.internal_reservation.core.domain.reservation.models.ReservationStatus;
import lombok.Getter;

@Getter
public class AdminReservationStatusUpdateInput {
  @Schema(
      description = "변경할 예약 상태",
      example = "CONFIRMED"
  )
  @NotNull
  private ReservationStatus status;

  @Schema(
      description = "거절 사유 (REJECTED 시 필수)",
      example = "신청 내용 부적합"
  )
  @Nullable
  private String rejectionReason;

  @AssertTrue(message = "거절(REJECTED) 상태 설정 시 거절 사유 필수")
  public boolean isRejectionReasonPresentWhenRejected() {
    if (status != ReservationStatus.REJECTED) {
      return true;
    }

    return rejectionReason != null && !rejectionReason.isBlank();
  }
}