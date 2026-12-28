package la.owl.internal_reservation.api.member.signin;

import java.time.LocalDateTime;

import org.apache.commons.lang3.tuple.Pair;
import org.apache.commons.lang3.tuple.Triple;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import la.owl.internal_reservation.api.member.signin.dto.SigninDto;
import la.owl.internal_reservation.api.member.signin.dto.SigninInput;
import la.owl.internal_reservation.core.domain.member.MemberRepo;
import la.owl.internal_reservation.core.domain.member.models.Member;
import la.owl.internal_reservation.core.domain.member.models.RefreshToken;
import la.owl.internal_reservation.core.global.security.SecurityExceptions;
import la.owl.internal_reservation.core.global.security.jwt.SecurityJwtTokenProvider;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SigninService {
  private final MemberRepo memberRepo;
  private final PasswordEncoder passwordEncoder;
  private final SecurityJwtTokenProvider tokenProvider;
  private final AuthenticationManager authenticationManager;

  /**
   * 로그인
   */
  @Transactional
  public SigninDto signin(SigninInput input) {
    Member member = memberRepo
        .findByEmail(input.getEmail())
        .orElseThrow(() -> new SecurityExceptions.UnauthorizedException());

    boolean isPasswordValid = passwordEncoder.matches(
        input.getPassword(),
        member.getPassword()
    );
    if (!isPasswordValid) {
      throw new SecurityExceptions.UnauthorizedException();
    }

    // 토큰 생성
    Pair<String, RefreshToken> tokenGroupPair = createTokenGroup(
        input,
        member.getId().toString()
    );
    String rawAccessToken = tokenGroupPair.getLeft();
    RefreshToken refreshToken = tokenGroupPair.getRight();

    // 리프레시 토큰 등록
    member.setRefreshToken(refreshToken);
    memberRepo.save(member);

    return SigninDto.create(
        rawAccessToken,
        refreshToken.getToken()
    );
  }

  /**
   * 토큰 그룹 생성
   * 
   * @return 액세스 토큰, 리프레시 토큰
   */
  private Pair<String, RefreshToken> createTokenGroup(
      SigninInput input,
      String memberId
  ) {
    Authentication authentication = authenticate(
        input.getEmail(),
        input.getPassword()
    );

    String rawAccessToken = tokenProvider
        .createAccessToken(authentication, memberId)
        .getLeft();

    Triple<String, LocalDateTime, LocalDateTime> rawRefreshTokenTriple = //
        tokenProvider.createRefreshToken(authentication, memberId);

    RefreshToken refreshToken = RefreshToken.create(
        rawRefreshTokenTriple.getLeft(),
        rawRefreshTokenTriple.getMiddle(),
        rawRefreshTokenTriple.getRight()
    );

    return Pair.of(
        rawAccessToken,
        refreshToken
    );
  }

  /**
   * 인증 처리
   */
  private Authentication authenticate(
      String username,
      String password
  ) {
    UsernamePasswordAuthenticationToken authenticationToken = //
        new UsernamePasswordAuthenticationToken(username, password);

    Authentication authentication = //
        authenticationManager.authenticate(authenticationToken);

    return authentication;
  }

}
