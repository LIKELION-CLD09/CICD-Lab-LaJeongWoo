package la.owl.internal_reservation.core.global.web;

import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.annotation.JsonAutoDetect;

@Configuration
public class JacksonConfig {

  @Bean
  public JsonMapperBuilderCustomizer fieldNameJsonPropertyCustomizer() {
    return builder -> builder.changeDefaultVisibility(visibility -> visibility
        .withFieldVisibility(JsonAutoDetect.Visibility.ANY)
        .withGetterVisibility(JsonAutoDetect.Visibility.NONE)
        // 'is' 접두 빠지는 문제 해결
        .withIsGetterVisibility(JsonAutoDetect.Visibility.NONE));
  }
}
