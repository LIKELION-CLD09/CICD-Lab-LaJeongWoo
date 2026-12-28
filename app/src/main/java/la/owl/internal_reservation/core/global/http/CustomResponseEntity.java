package la.owl.internal_reservation.core.global.http;

import org.jspecify.annotations.Nullable;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

/**
 * 공통 응답 규격 (봉투 패턴)
 */

@Data
@Builder
public class CustomResponseEntity<T> {
  @NotBlank
  @Schema(description = "응답 코드")
  private String code;

  @NotBlank
  @Schema(description = "응답 메세지")
  private String message;

  @Nullable
  @Schema(description = "데이터")
  private T data;

  /**
   * 단순 성공시
   */
  public static <T> CustomResponseEntity<T> ok(T data) {
    return new CustomResponseEntity<>("OK", "OK", data);
  }
}
