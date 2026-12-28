package la.owl.internal_reservation.api.member.refresh.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RefreshTokenDto {
  @Schema(description = "액세스 토큰", example = "test")
  @NotBlank
  private String accessToken;

  @Schema(description = "리프레시 토큰", example = "test")
  @NotBlank
  private String refreshToken;

  public static RefreshTokenDto create(
      String accessToken,
      String refreshToken
  ) {
    return new RefreshTokenDto(accessToken, refreshToken);
  }
}