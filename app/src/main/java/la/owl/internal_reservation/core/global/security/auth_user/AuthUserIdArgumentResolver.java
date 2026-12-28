package la.owl.internal_reservation.core.global.security.auth_user;

import java.util.UUID;

import org.springframework.core.MethodParameter;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

/**
 * 인증된 사용자 ID 주입 핸들러
 */
@Component
public class AuthUserIdArgumentResolver implements HandlerMethodArgumentResolver {
  @Override
  public boolean supportsParameter(MethodParameter parameter) {
    boolean isAuthUserId = parameter.hasParameterAnnotation(AuthUserId.class);
    if (!isAuthUserId) {
      return false;
    }

    boolean isUUID = UUID.class.equals(parameter.getParameterType());
    return isUUID;
  }

  @Override
  public Object resolveArgument(
      MethodParameter parameter,
      ModelAndViewContainer mavContainer,
      NativeWebRequest webRequest,
      WebDataBinderFactory binderFactory
  ) {
    /**
     * Security에서 Authentication 가져오기
     */
    Authentication authentication = SecurityContextHolder
        .getContext()
        .getAuthentication();

    /**
     * 인증된 사용자 ID
     */
    UUID userId = UUID.fromString(
        parseUser(authentication).getUsername()
    );

    return userId;
  }

  /**
   * Authentication에서 User 추출
   */
  private User parseUser(Authentication authentication) {
    User user = (User) authentication.getPrincipal();

    return user;
  }
}
