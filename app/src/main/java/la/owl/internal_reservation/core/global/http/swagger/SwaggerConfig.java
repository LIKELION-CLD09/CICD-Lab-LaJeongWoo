package la.owl.internal_reservation.core.global.http.swagger;

import java.util.Arrays;
import java.util.stream.Collectors;

import org.springdoc.core.customizers.OperationCustomizer;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.annotation.JsonAutoDetect;

import io.swagger.v3.core.jackson.ModelResolver;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.ObjectSchema;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.responses.ApiResponse;
import la.owl.internal_reservation.core.global.http.swagger.api_exception.CustomApiExceptionDocumentHelper;
import la.owl.internal_reservation.core.global.http.swagger.api_exception.CustomApiExceptions;
import tools.jackson.databind.json.JsonMapper;

@Configuration
@SecurityScheme(
    name = SwaggerSecurityConst.BEARER_AUTH,
    type = SecuritySchemeType.HTTP,
    scheme = "bearer",
    bearerFormat = "JWT"
)
public class SwaggerConfig {
  @Bean
  public OpenAPI openAPI() {
    return new OpenAPI()
        .info(
            new Info()
                .title("Internal Reservation API")
                .version("v1")
        );
  }

  /**
   * Swagger UI 그룹: 일반 사용자 API (api 패키지)
   */
  @Bean
  public GroupedOpenApi userOpenApi(OperationCustomizer apiExceptionsCustomizer) {
    return GroupedOpenApi.builder()
        .group("user")
        .displayName("일반 사용자 API")
        .packagesToScan("la.owl.internal_reservation.api")
        .addOperationCustomizer(apiExceptionsCustomizer)
        .build();
  }

  /**
   * Swagger UI 그룹: 관리자 API (admin_api 패키지)
   */
  @Bean
  public GroupedOpenApi adminOpenApi(OperationCustomizer apiExceptionsCustomizer) {
    return GroupedOpenApi.builder()
        .group("admin")
        .displayName("관리자 API")
        .packagesToScan("la.owl.internal_reservation.admin_api")
        .addOperationCustomizer(apiExceptionsCustomizer)
        .build();
  }

  /**
   * API Response 섹션 문서 등록 커스텀
   */
  @Bean
  public OperationCustomizer apiExceptionsCustomizer() {
    return (operation, handlerMethod) -> {
      CustomApiExceptions targetAnnotation = //
          handlerMethod.getMethodAnnotation(CustomApiExceptions.class);
      if (targetAnnotation == null) {
        return operation;
      }

      // 상태 코드로 문서 그룹화
      var groupedDocsByStatus =
          // 어노테이션에 명시된 예외 클래스 목록
          Arrays.stream(targetAnnotation.value())
              // 예외 클래스에서 문서 정보 파싱
              .map(CustomApiExceptionDocumentHelper::parseDocument)
              // 문서 정보가 없는 경우 제외
              .flatMap(it -> it.stream())
              // 상태 코드로 그룹화
              .collect(Collectors.groupingBy(doc -> doc.httpStatus()));

      groupedDocsByStatus.forEach(
          (status, docs) -> {
            String httpStatusCode = String.valueOf(status.value());

            // 이미 Swagger가 만든 API Response가 있으면 가져오고 없으면 새로 생성
            ApiResponse response = operation
                .getResponses()
                .getOrDefault(httpStatusCode, new ApiResponse());

            // API Response Description 섹션에 메타데이터 작성
            response.setDescription(
                docs.stream()
                    .map(doc -> doc.description())
                    .collect(Collectors.joining("\n"))
            );

            // Content에 공통 에러 바디 작성
            {
              // CustomResponseEntity의 필드명과 일치해야함
              var schema = new ObjectSchema()
                  .addProperty("code", new StringSchema())
                  .addProperty("message", new StringSchema())
                  .addProperty("data", new ObjectSchema());

              Content content = new Content();
              content.addMediaType(
                  "application/json",
                  new MediaType().schema(schema)
              );

              response.setContent(content);
            }

            operation.getResponses().addApiResponse(httpStatusCode, response);
          });

      return operation;
    };
  }

  @Bean
  public ModelResolver modelResolver() {
    // Swagger가 모델 분석할 때 사용하는 ObjectMapper
    JsonMapper jsonMapper = JsonMapper.builder()
        .changeDefaultVisibility(checker -> checker
            .withFieldVisibility(JsonAutoDetect.Visibility.ANY)
            .withGetterVisibility(JsonAutoDetect.Visibility.NONE)
            .withIsGetterVisibility(JsonAutoDetect.Visibility.NONE)
        )
        .build();

    return new ModelResolver(jsonMapper);
  }
}
