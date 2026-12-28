package la.owl.internal_reservation.core.domain.member;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import la.owl.internal_reservation.core.domain.member.models.Member;

@Repository
public interface MemberRepo extends JpaRepository<Member, UUID> {
  Optional<Member> findByEmail(String email);
}
