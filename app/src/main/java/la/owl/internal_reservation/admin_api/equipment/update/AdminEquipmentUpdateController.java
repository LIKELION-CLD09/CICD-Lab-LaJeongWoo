package la.owl.internal_reservation.admin_api.equipment.update;

import java.util.UUID;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import la.owl.internal_reservation.admin_api.equipment.update.dto.EquipmentUpdateInput;
import la.owl.internal_reservation.core.domain.resource.ResourceExceptions.ResourceNotFoundException;
import la.owl.internal_reservation.core.domain.resource.ResourceExceptions.ResourceTypeMismatchException;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;
import la.owl.internal_reservation.core.global.security.authorization.AdminAuthorized;
import la.owl.internal_reservation.core.global.http.swagger.SwaggerSecurityConst;
import la.owl.internal_reservation.core.global.http.swagger.api_exception.CustomApiExceptions;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = SwaggerSecurityConst.BEARER_AUTH)
@Tag(name = "Equipment")
@RestController
@RequiredArgsConstructor
@AdminAuthorized
public class AdminEquipmentUpdateController {
  private final AdminEquipmentUpdateService equipmentUpdateService;

  @Operation(summary = "장비 수정")
  @CustomApiExceptions({
      ResourceNotFoundException.class,
      ResourceTypeMismatchException.class
  })
  @PutMapping("/admin-api/v1/equipments/{resourceId}")
  public CustomResponseEntity<UUID> updateEquipment(
      @PathVariable
      UUID resourceId,
      @Valid
      @RequestBody
      EquipmentUpdateInput input
  ) {
    UUID updatedId = equipmentUpdateService.updateEquipment(resourceId, input);

    return CustomResponseEntity.ok(updatedId);
  }
}