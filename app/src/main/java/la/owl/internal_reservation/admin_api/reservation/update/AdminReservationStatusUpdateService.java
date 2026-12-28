package la.owl.internal_reservation.admin_api.reservation.update;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import la.owl.internal_reservation.admin_api.reservation.update.dto.AdminReservationStatusUpdateInput;
import la.owl.internal_reservation.core.domain.member.MemberExceptions;
import la.owl.internal_reservation.core.domain.member.MemberRepo;
import la.owl.internal_reservation.core.domain.member.models.Member;
import la.owl.internal_reservation.core.domain.reservation.ReservationExceptions;
import la.owl.internal_reservation.core.domain.reservation.ReservationRepo;
import la.owl.internal_reservation.core.domain.reservation.models.Reservation;
import la.owl.internal_reservation.core.domain.reservation.models.ReservationStatus;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminReservationStatusUpdateService {
  private final ReservationRepo reservationRepo;
  private final MemberRepo memberRepo;

  /**
   * 관리자 예약 상태 변경
   */
  @Transactional
  public UUID updateStatus(
      UUID reservationId,
      UUID adminId,
      AdminReservationStatusUpdateInput input
  ) {
    Reservation reservation = reservationRepo.findById(reservationId)
        .orElseThrow(() -> new ReservationExceptions.NotFoundException());

    if (
      !ReservationStatus.isAdminStatusUpdateAllowed(
          reservation.getStatus(),
          input.getStatus()
      )
    ) {
      throw new ReservationExceptions.StatusUpdateNotAllowedException();
    }

    Member admin = memberRepo.findById(adminId)
        .orElseThrow(() -> new MemberExceptions.MemberNotFoundException());

    reservation.updateStatusByAdmin(
        admin,
        input.getStatus(),
        input.getRejectionReason()
    );
    reservationRepo.save(reservation);

    return reservation.getId();
  }

}