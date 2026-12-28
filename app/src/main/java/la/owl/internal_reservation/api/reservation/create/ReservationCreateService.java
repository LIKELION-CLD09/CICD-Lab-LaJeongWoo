package la.owl.internal_reservation.api.reservation.create;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import la.owl.internal_reservation.api.reservation.create.dto.ReservationCreateInput;
import la.owl.internal_reservation.core.domain.member.MemberExceptions;
import la.owl.internal_reservation.core.domain.member.MemberRepo;
import la.owl.internal_reservation.core.domain.member.models.Member;
import la.owl.internal_reservation.core.domain.reservation.ReservationRepo;
import la.owl.internal_reservation.core.domain.reservation.models.Reservation;
import la.owl.internal_reservation.core.domain.resource.ResourceExceptions;
import la.owl.internal_reservation.core.domain.resource.ResourceRepo;
import la.owl.internal_reservation.core.domain.resource.models.Resource;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReservationCreateService {
  private final ReservationRepo reservationRepo;
  private final ReservationCreateValidator reservationCreateValidator;
  private final ResourceRepo resourceRepo;
  private final MemberRepo memberRepo;

  /**
   * 예약 생성
   */
  @Transactional
  public UUID createReservation(
      ReservationCreateInput input,
      UUID memberId
  ) {
    Member member = memberRepo.findById(memberId)
        .orElseThrow(() -> new MemberExceptions.MemberNotFoundException());

    Resource resource = resourceRepo.findByIdForUpdate(input.getResourceId())
        .orElseThrow(() -> new ResourceExceptions.ResourceNotFoundException());

    // 예약 신청 유효성 검사
    reservationCreateValidator.validateOrThrow(
        input.getStartAt(),
        input.getEndAt(),
        resource
    );

    Reservation reservation = Reservation.create(
        member,
        resource,
        input.getStartAt(),
        input.getEndAt(),
        input.getPurpose()
    );

    reservationRepo.save(reservation);

    return reservation.getId();
  }
}