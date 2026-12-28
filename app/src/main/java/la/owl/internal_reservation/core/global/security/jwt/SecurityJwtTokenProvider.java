package la.owl.internal_reservation.core.global.security.jwt;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.crypto.SecretKey;

import org.apache.commons.lang3.tuple.Triple;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.Getter;

/**
 * Security 전용 JWT 토큰 생성/검증
 */
@Component
public class SecurityJwtTokenProvider {
  private final SecretKey secretKey;
  private final Duration accessTokenDuration;

  @Getter
  private final Duration refreshTokenDuration;

  public SecurityJwtTokenProvider(
      @Value("${app.jwt.secret}")
      String secretKeyStr,

      @Value("${app.jwt.access-token-duration}")
      Duration accessTokenDuration,

      @Value("${app.jwt.refresh-token-duration}")
      Duration refreshTokenDuration
  ) {
    this.secretKey = Keys.hmacShaKeyFor(secretKeyStr.getBytes());
    this.accessTokenDuration = accessTokenDuration;
    this.refreshTokenDuration = refreshTokenDuration;
  }

  /**
   * 액세스 토큰 생성
   * 
   * @return 토큰, 생성 시간, 만료 시간
   */
  public Triple<String, LocalDateTime, LocalDateTime> createAccessToken(
      Authentication authentication,
      String userId
  ) {
    LocalDateTime now = LocalDateTime.now();
    LocalDateTime expiredAt = now.plus(accessTokenDuration);

    String token = buildToken(
        authentication,
        userId,
        expiredAt
    );

    return Triple.of(
        token,
        now,
        expiredAt
    );
  }

  /**
   * 리프레시 토큰 생성
   * 
   * @return 토큰, 생성 시간, 만료 시간
   */
  public Triple<String, LocalDateTime, LocalDateTime> createRefreshToken(
      Authentication authentication,
      String userId
  ) {
    LocalDateTime now = LocalDateTime.now();
    LocalDateTime expiredAt = now.plus(refreshTokenDuration);

    String token = buildToken(
        authentication,
        userId,
        expiredAt
    );

    return Triple.of(
        token,
        now,
        expiredAt
    );
  }

  /**
   * 토큰에서 서큐리티용 사용자 정보 추출
   */
  public Authentication getAuthentication(String token) {
    Claims claims = Jwts
        .parser()
        .verifyWith(secretKey)
        .build()
        .parseSignedClaims(token)
        .getPayload();

    String userId = claims.get("userId", String.class);
    List<SimpleGrantedAuthority> authorities = extractAuthorities(claims.get("roles"));

    User user = new User(
        userId,
        "",
        authorities
    );

    return new UsernamePasswordAuthenticationToken(
        user,
        token,
        authorities
    );
  }

  /**
   * 토큰 검증
   */
  public boolean validateTokenOrThrow(String token) {
    Jwts.parser()
        .verifyWith(secretKey)
        .build()
        .parseSignedClaims(token);

    return true;
  }

  /**
   * 토큰 빌드
   */
  private String buildToken(
      Authentication authentication,
      String userId,
      LocalDateTime expiredAt
  ) {
    Date expiredAtDate = Date.from(
        expiredAt
            .atZone(ZoneId.systemDefault())
            .toInstant()
    );

    List<String> roles = authentication
        .getAuthorities()
        .stream()
        .map(it -> it.getAuthority())
        .collect(Collectors.toList());

    return Jwts.builder()
        .subject(authentication.getName())
        .claim("userId", userId)
        .claim("roles", roles)
        .signWith(secretKey)
        .expiration(expiredAtDate)
        .compact();
  }

  /**
   * 권한 정보 추출
   */
  private List<SimpleGrantedAuthority> extractAuthorities(Object rolesClaim) {
    // 권한 없는 경우 빈 리스트 리턴
    if (!(rolesClaim instanceof Collection<?> roles)) {
      return List.of();
    }

    return roles.stream()
        .map(role -> {
          return new SimpleGrantedAuthority(role.toString());
        })
        .collect(Collectors.toList());
  }
}
