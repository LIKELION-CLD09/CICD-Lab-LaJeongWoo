package la.owl.internal_reservation.core.global.bootstrap;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import la.owl.internal_reservation.core.domain.member.MemberRepo;
import la.owl.internal_reservation.core.domain.member.models.Member;
import lombok.RequiredArgsConstructor;

/**
 * 서버 시작 시, 기본 관리자 계정이 없으면 생성
 */
@Component
@RequiredArgsConstructor
public class AdminMemberBootstrap implements ApplicationRunner {
  private static final String ADMIN_EMAIL = "admin@example.com";
  private static final String ADMIN_PASSWORD = "asdasd123!!";
  private static final String ADMIN_MEMBER_NAME = "관리자";

  private final MemberRepo memberRepo;
  private final PasswordEncoder passwordEncoder;

  @Override
  @Transactional
  public void run(ApplicationArguments args) {
    boolean adminExists = memberRepo
        .findByEmail(ADMIN_EMAIL)
        .isPresent();
    if (adminExists) {
      return;
    }

    String encodedPassword = passwordEncoder.encode(ADMIN_PASSWORD);
    Member admin = Member.createAdmin(
        ADMIN_EMAIL,
        encodedPassword,
        ADMIN_MEMBER_NAME
    );

    memberRepo.save(admin);
  }
}