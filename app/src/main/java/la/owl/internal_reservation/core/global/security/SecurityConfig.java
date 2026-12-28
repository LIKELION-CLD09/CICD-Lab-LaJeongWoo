package la.owl.internal_reservation.core.global.security;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import la.owl.internal_reservation.core.global.security.jwt.SecurityJwtAuthenticationFilter;
import la.owl.internal_reservation.core.global.security.paths.SecurityPaths;

/**
 * 서큐리티 설정
 */
@Configuration
@EnableMethodSecurity
public class SecurityConfig {
  /**
   * 비밀번호 인코더
   */
  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public AuthenticationManager authenticationManager(
      UserDetailsService userDetailsService,
      PasswordEncoder passwordEncoder
  ) {
    DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
    provider.setPasswordEncoder(passwordEncoder);

    return new ProviderManager(provider);
  }

  @Bean
  public SecurityFilterChain securityFilterChain(
      HttpSecurity http,
      SecurityJwtAuthenticationFilter securityJwtAuthenticationFilter
  ) throws Exception {
    http
        // CORS 설정
        .cors(cors -> cors.configurationSource(corsConfigurationSource()))
        // CSRF 비활성
        .csrf(csrf -> csrf.disable())
        // 세션 X, JWT로 대체
        .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        // Public 경로 허용
        .authorizeHttpRequests(
            authCustomizer -> {
              // Public 경로 허용
              SecurityPaths.PUBLIC_ENDPOINTS.forEach(publicEndPoint -> {
                authCustomizer.requestMatchers(
                    publicEndPoint.getMethod(),
                    publicEndPoint.getPathPattern()
                ).permitAll();
              });

              // 나머지 경로 인증 필요
              authCustomizer.anyRequest().authenticated();
            })
        .addFilterBefore(
            securityJwtAuthenticationFilter,
            UsernamePasswordAuthenticationFilter.class
        );

    return http.build();
  }

  @Bean
  public CorsConfigurationSource corsConfigurationSource() {
    CorsConfiguration config = new CorsConfiguration();

    // 허용할 도메인
    config.setAllowedOriginPatterns(List.of("*"));
    // 허용할 HTTP 메서드
    config.setAllowedMethods(List.of("*"));
    // 허용할 요청 헤더
    config.setAllowedHeaders(List.of("*"));
    // 쿠키, 인증 포함 요청 허용
    config.setAllowCredentials(true);

    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", config);

    return source;
  }
}
