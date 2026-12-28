package la.owl.internal_reservation.core.global.security.user_details;

import java.util.List;
import java.util.UUID;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import la.owl.internal_reservation.core.domain.member.models.Member;
import lombok.Getter;

@Getter
public class CustomUserDetails extends User {
  private final UUID userId;

  public CustomUserDetails(Member member) {
    super(
        member.getEmail(),
        member.getPassword(),
        List.of(
            new SimpleGrantedAuthority(member.getRole().name())
        )
    );
    this.userId = member.getId();
  }
}