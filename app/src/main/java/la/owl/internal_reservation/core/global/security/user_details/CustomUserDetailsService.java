package la.owl.internal_reservation.core.global.security.user_details;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import la.owl.internal_reservation.core.domain.member.MemberRepo;
import la.owl.internal_reservation.core.domain.member.models.Member;
import lombok.RequiredArgsConstructor;

/**
 * Security에 유저 정보 제공 서비스
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
  private final MemberRepo memberRepo;

  /**
   * 유저 정보 조회 (로그인 시 username = email)
   */
  @Override
  public CustomUserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    Member member = memberRepo
        .findByEmail(username)
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));

    return new CustomUserDetails(member);
  }
}