package la.owl.internal_reservation.admin_api.reservation.update;

import java.util.UUID;

import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import la.owl.internal_reservation.admin_api.reservation.update.dto.AdminReservationStatusUpdateInput;
import la.owl.internal_reservation.core.domain.member.MemberExceptions.MemberNotFoundException;
import la.owl.internal_reservation.core.domain.reservation.ReservationExceptions.NotFoundException;
import la.owl.internal_reservation.core.domain.reservation.ReservationExceptions.StatusUpdateNotAllowedException;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;
import la.owl.internal_reservation.core.global.http.swagger.SwaggerSecurityConst;
import la.owl.internal_reservation.core.global.http.swagger.api_exception.CustomApiExceptions;
import la.owl.internal_reservation.core.global.security.auth_user.AuthUserId;
import la.owl.internal_reservation.core.global.security.authorization.AdminAuthorized;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = SwaggerSecurityConst.BEARER_AUTH)
@Tag(name = "Reservation")
@RestController
@RequiredArgsConstructor
@AdminAuthorized
public class AdminReservationStatusUpdateController {
  private final AdminReservationStatusUpdateService adminReservationStatusUpdateService;

  @Operation(summary = "예약 상태 변경")
  @CustomApiExceptions({
      NotFoundException.class,
      StatusUpdateNotAllowedException.class,
      MemberNotFoundException.class,
  })
  @PatchMapping("/admin-api/v1/reservations/{reservationId}/status")
  public CustomResponseEntity<UUID> updateStatus(
      @AuthUserId
      UUID adminId,

      @PathVariable
      UUID reservationId,

      @Valid
      @RequestBody
      AdminReservationStatusUpdateInput input
  ) {
    UUID updatedId = adminReservationStatusUpdateService.updateStatus(
        reservationId,
        adminId,
        input
    );

    return CustomResponseEntity.ok(updatedId);
  }
}