package la.owl.internal_reservation.core.domain.member.models;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class RefreshToken {
  @Column(
      name = "refresh_token",
      columnDefinition = "TEXT"
  )
  private String token;

  @Column(name = "refresh_token_created_at")
  private LocalDateTime createdAt;

  @Column(name = "refresh_token_expired_at")
  private LocalDateTime expiredAt;

  public static RefreshToken create(
      String token,
      LocalDateTime createdAt,
      LocalDateTime expiredAt
  ) {
    return new RefreshToken(token, createdAt, expiredAt);
  }

  /**
   * 토큰 일치 여부 확인.
   */
  public boolean isMatched(String rawToken) {
    return this.token.equals(rawToken);
  }

  /**
   * 만료 여부 확인.
   */
  public boolean isExpired(LocalDateTime now) {
    return this.expiredAt.isAfter(now);
  }
}