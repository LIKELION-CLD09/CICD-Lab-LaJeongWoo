package la.owl.internal_reservation.api.reservation.create.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class ReservationCreateInput {
  @Schema(
      description = "자원 ID",
      example = "123e4567-e89b-12d3-a456-426614174000"
  )
  @NotNull
  private UUID resourceId;

  @Schema(
      description = "예약 시작 시간 (분, 초는 0으로 고정)",
      example = "2026-01-01T00:00:00Z"
  )
  @NotNull
  private LocalDateTime startAt;

  @Schema(
      description = "예약 종료 시간 (분, 초는 0으로 고정)",
      example = "2026-01-01T00:00:00Z"
  )
  @NotNull
  private LocalDateTime endAt;

  @Schema(description = "예약 목적", example = "회의")
  @NotBlank
  private String purpose;
}
