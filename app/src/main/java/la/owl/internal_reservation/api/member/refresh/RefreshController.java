package la.owl.internal_reservation.api.member.refresh;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import la.owl.internal_reservation.api.member.refresh.dto.RefreshInput;
import la.owl.internal_reservation.api.member.refresh.dto.RefreshTokenDto;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;
import lombok.RequiredArgsConstructor;

@Tag(name = "Member")
@RestController
@RequiredArgsConstructor
public class RefreshController {
  private final RefreshService refreshService;

  @Operation(summary = "리프레시 토큰 갱신")
  @PostMapping("/api/v1/auth/refresh")
  public CustomResponseEntity<RefreshTokenDto> refresh(
      @Valid
      @RequestBody
      RefreshInput input
  ) {
    RefreshTokenDto tokens = refreshService.refresh(input);

    return CustomResponseEntity.ok(tokens);
  }
}