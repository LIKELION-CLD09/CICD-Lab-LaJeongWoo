package la.owl.internal_reservation.api.member.remove;

import java.util.UUID;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import la.owl.internal_reservation.core.domain.member.MemberExceptions;
import la.owl.internal_reservation.core.domain.member.MemberRepo;
import la.owl.internal_reservation.core.domain.member.models.Member;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberRemoveService {
  private final MemberRepo memberRepo;

  /**
   * 회원 탈퇴
   */
  @Transactional
  public UUID removeMember(UUID memberId) {
    Member member = memberRepo.findById(memberId)
        .orElseThrow(MemberExceptions.MemberNotFoundException::new);

    member.softDelete();
    memberRepo.save(member);

    return member.getId();
  }
}
