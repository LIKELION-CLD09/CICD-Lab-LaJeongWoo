package la.owl.internal_reservation.api.reservation.create;

import java.util.UUID;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import la.owl.internal_reservation.api.reservation.create.dto.ReservationCreateInput;
import la.owl.internal_reservation.core.domain.member.MemberExceptions.MemberNotFoundException;
import la.owl.internal_reservation.core.domain.reservation.ReservationExceptions.TimeNotValidException;
import la.owl.internal_reservation.core.domain.resource.ResourceExceptions.ResourceNotFoundException;
import la.owl.internal_reservation.core.domain.resource.ResourceExceptions.UnavailableException;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;
import la.owl.internal_reservation.core.global.http.swagger.SwaggerSecurityConst;
import la.owl.internal_reservation.core.global.http.swagger.api_exception.CustomApiExceptions;
import la.owl.internal_reservation.core.global.security.auth_user.AuthUserId;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = SwaggerSecurityConst.BEARER_AUTH)
@Tag(name = "Reservation")
@RestController
@RequiredArgsConstructor
public class ReservationCreateController {
  private final ReservationCreateService reservationCreateService;

  @Operation(summary = "예약 신청")
  @CustomApiExceptions({
      MemberNotFoundException.class,
      ResourceNotFoundException.class,
      TimeNotValidException.class,
      UnavailableException.class,
  })
  @PostMapping("/api/v1/reservations")
  public CustomResponseEntity<UUID> createReservation(
      @AuthUserId
      UUID memberId,

      @Valid
      @RequestBody
      ReservationCreateInput input
  ) {
    UUID reservationId = reservationCreateService.createReservation(input, memberId);

    return CustomResponseEntity.ok(reservationId);
  }
}