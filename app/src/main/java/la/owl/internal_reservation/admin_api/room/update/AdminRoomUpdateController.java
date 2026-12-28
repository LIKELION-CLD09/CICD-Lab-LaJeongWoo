package la.owl.internal_reservation.admin_api.room.update;

import java.util.UUID;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import la.owl.internal_reservation.admin_api.room.update.dto.RoomUpdateInput;
import la.owl.internal_reservation.core.domain.resource.ResourceExceptions.ResourceNotFoundException;
import la.owl.internal_reservation.core.domain.resource.ResourceExceptions.ResourceTypeMismatchException;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;
import la.owl.internal_reservation.core.global.security.authorization.AdminAuthorized;
import la.owl.internal_reservation.core.global.http.swagger.SwaggerSecurityConst;
import la.owl.internal_reservation.core.global.http.swagger.api_exception.CustomApiExceptions;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = SwaggerSecurityConst.BEARER_AUTH)
@Tag(name = "Room")
@RestController
@RequiredArgsConstructor
@AdminAuthorized
public class AdminRoomUpdateController {
  private final AdminRoomUpdateService roomUpdateService;

  @Operation(summary = "회의실 수정")
  @CustomApiExceptions({
      ResourceNotFoundException.class,
      ResourceTypeMismatchException.class
  })
  @PutMapping("/admin-api/v1/rooms/{resourceId}")
  public CustomResponseEntity<UUID> updateRoom(
      @PathVariable
      UUID resourceId,
      @Valid
      @RequestBody
      RoomUpdateInput input
  ) {
    UUID updatedId = roomUpdateService.updateRoom(resourceId, input);

    return CustomResponseEntity.ok(updatedId);
  }
}