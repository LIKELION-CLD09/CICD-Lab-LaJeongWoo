package la.owl.internal_reservation.core.global.security.paths;

import org.springframework.http.HttpMethod;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;

import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;

/**
 * 서큐리티에서 식별해야할 엔드포인트 정보
 */
@Getter
public class SecurityEndpoint {
  /**
   * HTTP 메서드
   */
  private final HttpMethod method;
  /**
   * 경로 패턴
   */
  private final String pathPattern;
  /**
   * 경로 패턴 매처
   */
  private final RequestMatcher matcher;

  SecurityEndpoint(HttpMethod method, String pathPattern) {
    this.method = method;
    this.pathPattern = pathPattern;
    this.matcher = PathPatternRequestMatcher.withDefaults()
        .matcher(method, pathPattern);
  }

  /**
   * HTTP 메서드 + path 패턴 매칭
   */
  public boolean matches(HttpServletRequest request) {
    return matcher.matches(request);
  }
}