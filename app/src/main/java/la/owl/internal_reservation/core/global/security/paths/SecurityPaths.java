package la.owl.internal_reservation.core.global.security.paths;

import java.util.List;

import org.springframework.http.HttpMethod;

public class SecurityPaths {
  /**
   * Public 경로 목록
   */
  public static final List<SecurityEndpoint> PUBLIC_ENDPOINTS = List.of(
      // 헬스체크 경로
      new SecurityEndpoint(HttpMethod.GET, "/"),
      // 에러 경로
      new SecurityEndpoint(HttpMethod.GET, "/error"),
      // swagger
      new SecurityEndpoint(HttpMethod.GET, "/swagger-ui.html"),
      new SecurityEndpoint(HttpMethod.GET, "/swagger-ui/**"),
      new SecurityEndpoint(HttpMethod.GET, "/v3/api-docs/**"),
      // 버전 경로
      new SecurityEndpoint(HttpMethod.GET, "/api/version"),
      // 헬스 체크 경로
      new SecurityEndpoint(HttpMethod.GET, "/actuator/health"),
      // 회원 가입 경로
      new SecurityEndpoint(HttpMethod.POST, "/api/v1/auth/signup"),
      // 로그인 경로
      new SecurityEndpoint(HttpMethod.POST, "/api/v1/auth/signin"),
      // 리프레시 토큰 갱신 경로
      new SecurityEndpoint(HttpMethod.POST, "/api/v1/auth/refresh")
  );
}
