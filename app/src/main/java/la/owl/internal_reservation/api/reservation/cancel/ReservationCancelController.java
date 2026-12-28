package la.owl.internal_reservation.api.reservation.cancel;

import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import la.owl.internal_reservation.core.domain.reservation.ReservationExceptions.CancelNotAllowedException;
import la.owl.internal_reservation.core.domain.reservation.ReservationExceptions.NotFoundException;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;
import la.owl.internal_reservation.core.global.http.swagger.SwaggerSecurityConst;
import la.owl.internal_reservation.core.global.http.swagger.api_exception.CustomApiExceptions;
import la.owl.internal_reservation.core.global.security.auth_user.AuthUserId;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = SwaggerSecurityConst.BEARER_AUTH)
@Tag(name = "Reservation")
@RestController
@RequiredArgsConstructor
public class ReservationCancelController {
  private final ReservationCancelService reservationCancelService;

  @Operation(summary = "예약 본인 취소")
  @CustomApiExceptions({
      NotFoundException.class,
      CancelNotAllowedException.class,
  })
  @DeleteMapping("/api/v1/reservations/{reservationId}")
  public CustomResponseEntity<UUID> cancelReservation(
      @AuthUserId
      UUID memberId,

      @PathVariable
      UUID reservationId
  ) {
    UUID cancelledId = reservationCancelService.cancelReservation(
        reservationId,
        memberId
    );

    return CustomResponseEntity.ok(cancelledId);
  }
}