package la.owl.internal_reservation.api.member.signin;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import la.owl.internal_reservation.api.member.signin.dto.SigninDto;
import la.owl.internal_reservation.api.member.signin.dto.SigninInput;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;
import lombok.RequiredArgsConstructor;

@Tag(name = "Member")
@RestController
@RequiredArgsConstructor
public class SigninController {
  private final SigninService signinService;

  @Operation(summary = "로그인")
  @PostMapping("/api/v1/auth/signin")
  public CustomResponseEntity<SigninDto> signin(
      @Valid
      @RequestBody
      SigninInput input
  ) {
    SigninDto tokens = signinService.signin(input);

    return CustomResponseEntity.ok(tokens);
  }
}
