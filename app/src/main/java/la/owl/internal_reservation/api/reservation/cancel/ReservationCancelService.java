package la.owl.internal_reservation.api.reservation.cancel;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import la.owl.internal_reservation.core.domain.reservation.ReservationExceptions;
import la.owl.internal_reservation.core.domain.reservation.ReservationRepo;
import la.owl.internal_reservation.core.domain.reservation.models.Reservation;
import la.owl.internal_reservation.core.global.security.SecurityExceptions;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReservationCancelService {
  private final ReservationRepo reservationRepo;

  /**
   * 예약 본인 취소
   */
  @Transactional
  public UUID cancelReservation(
      UUID reservationId,
      UUID memberId
  ) {
    Reservation reservation = reservationRepo.findById(reservationId)
        .orElseThrow(() -> new ReservationExceptions.NotFoundException());

    if (!reservation.isOwner(memberId)) {
      throw new SecurityExceptions.ForbiddenException();
    }
    if (!reservation.isCancelable()) {
      throw new ReservationExceptions.CancelNotAllowedException();
    }
    if (!reservation.isBeforeStart(LocalDateTime.now())) {
      throw new ReservationExceptions.CancelNotAllowedException();
    }

    reservation.cancelByReservator();
    reservationRepo.save(reservation);

    return reservation.getId();
  }
}