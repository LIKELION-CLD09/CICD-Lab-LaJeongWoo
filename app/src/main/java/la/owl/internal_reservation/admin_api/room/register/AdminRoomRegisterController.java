package la.owl.internal_reservation.admin_api.room.register;

import java.util.UUID;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import la.owl.internal_reservation.admin_api.room.register.dto.RoomRegisterInput;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;
import la.owl.internal_reservation.core.global.security.authorization.AdminAuthorized;
import la.owl.internal_reservation.core.global.http.swagger.SwaggerSecurityConst;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = SwaggerSecurityConst.BEARER_AUTH)
@Tag(name = "Room")
@RestController
@RequiredArgsConstructor
@AdminAuthorized
public class AdminRoomRegisterController {
  private final AdminRoomRegisterService roomRegisterService;

  @Operation(summary = "회의실 등록")
  @PostMapping("/admin-api/v1/rooms")
  public CustomResponseEntity<UUID> registerRoom(
      @Valid
      @RequestBody
      RoomRegisterInput input
  ) {
    UUID resourceId = roomRegisterService.registerRoom(input);

    return CustomResponseEntity.ok(resourceId);
  }
}