package la.owl.internal_reservation.admin_api.resource.remove;

import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import la.owl.internal_reservation.core.domain.resource.ResourceExceptions.ResourceNotFoundException;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;
import la.owl.internal_reservation.core.global.http.swagger.SwaggerSecurityConst;
import la.owl.internal_reservation.core.global.http.swagger.api_exception.CustomApiExceptions;
import la.owl.internal_reservation.core.global.security.authorization.AdminAuthorized;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = SwaggerSecurityConst.BEARER_AUTH)
@Tag(name = "Resource")
@RestController
@RequiredArgsConstructor
@AdminAuthorized
public class AdminResourceRemoveController {
  private final AdminResourceRemoveService resourceRemoveService;

  @Operation(summary = "자원 삭제")
  @CustomApiExceptions({
      ResourceNotFoundException.class
  })
  @DeleteMapping("/admin-api/v1/resources/{resourceId}")
  public CustomResponseEntity<UUID> removeResource(
      @PathVariable
      UUID resourceId
  ) {
    UUID removedId = resourceRemoveService.removeResource(resourceId);

    return CustomResponseEntity.ok(removedId);
  }
}