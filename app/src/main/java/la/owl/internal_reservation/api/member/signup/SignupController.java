package la.owl.internal_reservation.api.member.signup;

import java.util.UUID;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import la.owl.internal_reservation.api.member.signup.dto.SignupInput;
import la.owl.internal_reservation.core.domain.member.MemberExceptions.EmailAlreadyExistsException;
import la.owl.internal_reservation.core.domain.member.MemberExceptions.MemberNotFoundException;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;
import la.owl.internal_reservation.core.global.http.swagger.api_exception.CustomApiExceptions;
import lombok.RequiredArgsConstructor;

@Tag(name = "Member")
@RestController
@RequiredArgsConstructor
public class SignupController {
  private final SignupService signupService;

  @Operation(summary = "회원 가입")
  @CustomApiExceptions({
      EmailAlreadyExistsException.class,
      MemberNotFoundException.class
  })
  @PostMapping("/api/v1/auth/signup")
  public CustomResponseEntity<UUID> signup(
      @Valid
      @RequestBody
      SignupInput input
  ) {
    UUID memberId = signupService.signup(input).getId();

    return CustomResponseEntity.ok(memberId);
  }
}
