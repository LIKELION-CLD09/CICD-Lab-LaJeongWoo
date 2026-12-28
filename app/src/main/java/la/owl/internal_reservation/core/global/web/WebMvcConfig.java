package la.owl.internal_reservation.core.global.web;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.JacksonJsonHttpMessageConverter;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import la.owl.internal_reservation.core.global.security.auth_user.AuthUserIdArgumentResolver;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {
  private final AuthUserIdArgumentResolver authUserIdArgumentResolver;

  @Override
  public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
    // 인증된 사용자 ID 주입 핸들러 등록
    resolvers.add(authUserIdArgumentResolver);
  }

  @Override
  public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
    // JacksonJsonHttpMessageConverter 타입의 컨버터 찾기
    converters.stream()
        .filter(JacksonJsonHttpMessageConverter.class::isInstance)
        .map(JacksonJsonHttpMessageConverter.class::cast)
        // 바이트 스트림 타입 지원 추가
        .forEach(converter -> {
          List<MediaType> supportedMediaTypes = //
              new ArrayList<>(converter.getSupportedMediaTypes());

          // 이미 지원하고 있으면 탈출
          if (supportedMediaTypes.contains(MediaType.APPLICATION_OCTET_STREAM)) {
            return;
          }

          supportedMediaTypes.add(MediaType.APPLICATION_OCTET_STREAM);
          converter.setSupportedMediaTypes(supportedMediaTypes);
        });
  }

}
