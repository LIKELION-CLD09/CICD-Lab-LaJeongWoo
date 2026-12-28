package la.owl.internal_reservation.admin_api.equipment.register;

import java.util.UUID;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import la.owl.internal_reservation.admin_api.equipment.register.dto.EquipmentRegisterInput;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;
import la.owl.internal_reservation.core.global.security.authorization.AdminAuthorized;
import la.owl.internal_reservation.core.global.http.swagger.SwaggerSecurityConst;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = SwaggerSecurityConst.BEARER_AUTH)
@Tag(name = "Equipment")
@RestController
@RequiredArgsConstructor
@AdminAuthorized
public class AdminEquipmentRegisterController {
  private final AdminEquipmentRegisterService equipmentRegisterService;

  @Operation(summary = "장비 등록")
  @PostMapping("/api/v1/admin/equipments")
  public CustomResponseEntity<UUID> registerEquipment(
      @Valid
      @RequestBody
      EquipmentRegisterInput input
  ) {
    UUID resourceId = equipmentRegisterService.registerEquipment(input);

    return CustomResponseEntity.ok(resourceId);
  }
}