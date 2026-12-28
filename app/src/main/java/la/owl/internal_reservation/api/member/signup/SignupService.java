package la.owl.internal_reservation.api.member.signup;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import la.owl.internal_reservation.api.member.signup.dto.SignupInput;
import la.owl.internal_reservation.core.domain.member.MemberExceptions;
import la.owl.internal_reservation.core.domain.member.MemberRepo;
import la.owl.internal_reservation.core.domain.member.models.Member;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SignupService {
  private final MemberRepo memberRepo;
  private final PasswordEncoder passwordEncoder;

  /**
   * 회원 가입
   */
  @Transactional
  public Member signup(SignupInput input) {
    // email 중복 체크
    if (input.getEmail() != null) {
      boolean isEmailExists = memberRepo
          .findByEmail(input.getEmail())
          .isPresent();

      if (isEmailExists) {
        throw new MemberExceptions.EmailAlreadyExistsException();
      }
    }

    // password 암호화
    String encodedPassword = passwordEncoder.encode(input.getPassword());

    Member member = Member.createMember(
        input.getEmail(),
        encodedPassword,
        input.getMemberName()
    );

    Member saved = memberRepo.save(member);

    return saved;
  }
}
