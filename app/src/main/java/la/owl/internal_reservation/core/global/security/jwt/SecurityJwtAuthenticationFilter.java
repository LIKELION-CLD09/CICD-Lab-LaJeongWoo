package la.owl.internal_reservation.core.global.security.jwt;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import la.owl.internal_reservation.core.global.exception.BaseException;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;
import la.owl.internal_reservation.core.global.security.SecurityExceptions;
import la.owl.internal_reservation.core.global.security.paths.SecurityPaths;
import tools.jackson.databind.ObjectMapper;

/**
 * Security JWT 인증 필터
 */
@Component
public class SecurityJwtAuthenticationFilter extends OncePerRequestFilter {
  private final SecurityJwtTokenProvider jwtTokenProvider;
  private final ObjectMapper objectMapper;

  public SecurityJwtAuthenticationFilter(
      SecurityJwtTokenProvider jwtTokenProvider,
      ObjectMapper objectMapper
  ) {
    this.jwtTokenProvider = jwtTokenProvider;
    this.objectMapper = objectMapper;
  }

  @Override
  protected boolean shouldNotFilter(HttpServletRequest request) {
    return SecurityPaths.PUBLIC_ENDPOINTS.stream()
        .anyMatch(publicEndPoint -> publicEndPoint.matches(request));
  }

  /**
   * 필터 내부 로직
   */
  @Override
  protected void doFilterInternal(
      HttpServletRequest request,
      HttpServletResponse response,
      FilterChain filterChain
  ) throws ServletException, IOException {
    try {
      String token = resolveToken(request);

      // 토큰이 없는 경우 패스
      if (token == null) {
        filterChain.doFilter(request, response);
        return;
      }

      // 토큰이 유효한 경우 인증 정보 홀딩
      if (jwtTokenProvider.validateTokenOrThrow(token)) {
        SecurityContextHolder
            .getContext()
            .setAuthentication(
                jwtTokenProvider.getAuthentication(token)
            );
      }

      filterChain.doFilter(request, response);
    } catch (ExpiredJwtException e) {
      // 만료된 토큰 예외 처리
      writeErrorResponse(response, new SecurityExceptions.ExpiredSecurityTokenException());

    } catch (Exception e) {
      // 알 수 없는 예외 처리
      String errorMessage = (e.getMessage() != null)
          ? e.getMessage()
          : "Unknown error";

      writeErrorResponse(
          response,
          new BaseException(
              "UNKNOWN",
              HttpStatus.INTERNAL_SERVER_ERROR,
              errorMessage
          )
      );
    }
  }

  /**
   * 토큰 추출
   */
  private String resolveToken(HttpServletRequest request) {
    String authorization = request.getHeader("Authorization");

    // 토큰이 없는 경우 null
    if (authorization == null) {
      return null;
    }
    // 토큰이 Bearer Prefix가 없는 경우 null
    if (!authorization.startsWith("Bearer ")) {
      return null;
    }

    return authorization.substring("Bearer ".length());
  }

  /**
   * 에러 응답으로 덮어쓰기
   */
  private void writeErrorResponse(
      HttpServletResponse response,
      BaseException exception
  ) throws IOException {
    // 에러 헤더 설정
    response.setStatus(exception.getHttpStatus().value());
    response.setContentType(MediaType.APPLICATION_JSON_VALUE);
    response.setCharacterEncoding("UTF-8");

    // 에러 Body 작성
    String body = objectMapper.writeValueAsString(
        CustomResponseEntity
            .builder()
            .code(exception.getCode())
            .message(exception.getMessage())
            .build()
    );

    // 에러 Body 덮어쓰기
    response.getWriter().write(body);
  }
}
