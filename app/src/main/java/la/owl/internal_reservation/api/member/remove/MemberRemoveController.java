package la.owl.internal_reservation.api.member.remove;

import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;
import la.owl.internal_reservation.core.global.http.swagger.SwaggerSecurityConst;
import la.owl.internal_reservation.core.global.security.auth_user.AuthUserId;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = SwaggerSecurityConst.BEARER_AUTH)
@Tag(name = "Member")
@RestController
@RequiredArgsConstructor
public class MemberRemoveController {
  private final MemberRemoveService memberRemoveService;

  @Operation(summary = "회원 탈퇴")
  @DeleteMapping("/api/v1/me")
  public CustomResponseEntity<UUID> removeMember(
      @AuthUserId
      UUID userId
  ) {
    UUID removedMemberId = memberRemoveService.removeMember(userId);

    return CustomResponseEntity.ok(removedMemberId);
  }
}
