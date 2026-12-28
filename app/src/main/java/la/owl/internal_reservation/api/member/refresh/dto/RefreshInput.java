package la.owl.internal_reservation.api.member.refresh.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class RefreshInput {
  @Schema(
      description = "리프레시 토큰",
      example = "eyJhbGciOiJIUzI1NiJ9..."
  )
  @NotBlank
  private String refreshToken;
}