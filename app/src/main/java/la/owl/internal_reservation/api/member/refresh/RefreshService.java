package la.owl.internal_reservation.api.member.refresh;

import java.time.LocalDateTime;
import java.util.UUID;

import org.apache.commons.lang3.tuple.Pair;
import org.apache.commons.lang3.tuple.Triple;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import io.jsonwebtoken.JwtException;
import la.owl.internal_reservation.api.member.refresh.dto.RefreshInput;
import la.owl.internal_reservation.api.member.refresh.dto.RefreshTokenDto;
import la.owl.internal_reservation.core.domain.member.MemberRepo;
import la.owl.internal_reservation.core.domain.member.models.Member;
import la.owl.internal_reservation.core.domain.member.models.RefreshToken;
import la.owl.internal_reservation.core.global.security.SecurityExceptions;
import la.owl.internal_reservation.core.global.security.jwt.SecurityJwtTokenProvider;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RefreshService {
  private final MemberRepo memberRepo;
  private final SecurityJwtTokenProvider tokenProvider;

  /**
   * 리프레시 토큰으로 액세스, 리프레시 토큰 재발급
   */
  @Transactional
  public RefreshTokenDto refresh(RefreshInput input) {
    String rawRefreshToken = input.getRefreshToken();

    Authentication authentication = authenticateRefreshToken(rawRefreshToken);
    String memberId = authentication.getName();

    Member member = memberRepo
        .findById(UUID.fromString(memberId))
        .orElseThrow(() -> new SecurityExceptions.UnauthorizedException());

    // 유효성 검사
    assertStoredRefreshTokenValid(member, rawRefreshToken);

    // 토큰 그룹 생성
    Pair<String, RefreshToken> tokenGroupPair = //
        createTokenGroup(authentication, memberId);

    String rawAccessToken = tokenGroupPair.getLeft();
    RefreshToken newRefreshToken = tokenGroupPair.getRight();

    // 리프레시 토큰 업데이트
    member.setRefreshToken(newRefreshToken);
    memberRepo.save(member);

    return RefreshTokenDto.create(
        rawAccessToken,
        newRefreshToken.getToken()
    );
  }

  /**
   * 리프레시 토큰 인증
   */
  private Authentication authenticateRefreshToken(String rawRefreshToken) {
    try {
      tokenProvider.validateTokenOrThrow(rawRefreshToken);
      return tokenProvider.getAuthentication(rawRefreshToken);
    } catch (JwtException | IllegalArgumentException exception) {
      throw new SecurityExceptions.UnauthorizedException();
    }
  }

  /**
   * 저장된 리프레시 토큰이 유효한지 확인
   */
  private void assertStoredRefreshTokenValid(
      Member member,
      String rawRefreshToken
  ) {
    RefreshToken storedRefreshToken = member.getRefreshToken();
    LocalDateTime now = LocalDateTime.now();

    // 저장된 리프레시 토큰이 없는 경우
    if (storedRefreshToken == null) {
      throw new SecurityExceptions.UnauthorizedException();
    }

    // 토큰이 일치하지 않는 경우
    boolean mismatched = !storedRefreshToken.isMatched(rawRefreshToken);
    // 토큰이 만료된 경우
    boolean expired = storedRefreshToken.isExpired(now);

    // 검토
    if (mismatched || expired) {
      throw new SecurityExceptions.UnauthorizedException();
    }
  }

  /**
   * 토큰 그룹 생성
   */
  private Pair<String, RefreshToken> createTokenGroup(
      Authentication authentication,
      String memberId
  ) {
    String rawAccessToken = tokenProvider
        .createAccessToken(authentication, memberId)
        .getLeft();

    Triple<String, LocalDateTime, LocalDateTime> rawRefreshTokenTriple = //
        tokenProvider.createRefreshToken(authentication, memberId);

    RefreshToken newRefreshToken = RefreshToken.create(
        rawRefreshTokenTriple.getLeft(),
        rawRefreshTokenTriple.getMiddle(),
        rawRefreshTokenTriple.getRight()
    );

    return Pair.of(rawAccessToken, newRefreshToken);
  }
}