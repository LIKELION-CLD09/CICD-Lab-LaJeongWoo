package la.owl.internal_reservation.api.member.signup.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class SignupInput {
  @Schema(
      description = "이메일",
      example = "asd@example.com"
  )
  @NotBlank
  @Email
  private String email;

  @Schema(
      description = "비밀번호",
      example = "asdasd123!!"
  )
  @NotBlank
  @Size(min = 4, max = 100)
  private String password;

  @Schema(
      description = "이름",
      example = "홍길동"
  )
  @NotBlank
  @Size(min = 1, max = 20)
  private String memberName;
}
