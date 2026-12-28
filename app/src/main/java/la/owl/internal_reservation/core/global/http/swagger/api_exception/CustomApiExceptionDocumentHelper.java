package la.owl.internal_reservation.core.global.http.swagger.api_exception;

import java.util.Arrays;
import java.util.Optional;

import org.springframework.http.HttpStatus;

import la.owl.internal_reservation.core.global.exception.BaseException;

/**
 * BaseException을 상속한 클래스에서 Swagger API Response 섹션에 작성할 메타데이터 파싱
 */
public class CustomApiExceptionDocumentHelper {
  /**
   * Swagger Error Response 섹션에 표시할 정보
   */
  public record Document(
      HttpStatus httpStatus,
      /**
       * ErrorCode : ErrorMessage 형식
       */
      String description
  ) {
  }

  /**
   * Exception 클래스에서 메타 정보 파싱
   */
  public static Optional<Document> parseDocument(
      // 파싱할 예외 클래스
      Class<? extends BaseException> exceptionClass
  ) {
    return StaticFiledParser.parseHttpStatus(exceptionClass)
        // Static 필드 값 파싱 시도
        .flatMap(
            httpStatus -> StaticFiledParser
                .parseDisplayMessage(exceptionClass)
                .map(description -> new Document(httpStatus, description))
        )
        // Static 파싱 실패시 -> 부모 클래스로 인스턴스 생성 후, 인스턴스 필드 값으로 대체
        .or(() -> parseFromParentInstance(exceptionClass));
  }

  /**
   * 부모 클래스로 인스턴스 생성 후, 인스턴스 필드 값 파싱
   */
  private static Optional<Document> parseFromParentInstance(
      Class<? extends BaseException> exceptionClass
  ) {
    try {
      // 공통 부모 인스턴스 생성
      BaseException instance = exceptionClass.getDeclaredConstructor().newInstance();
      // HttpStatus 가져오기
      HttpStatus httpStatus = instance.getHttpStatus();

      // Description 생성
      String description = String.format(
          "- %s : %s",
          instance.getCode(),
          instance.getMessage()
      );

      return Optional.of(new Document(httpStatus, description));
    } catch (ReflectiveOperationException ignored) {
      // 인스턴스 생성 실패 시 빈 옵션 반환
      return Optional.empty();
    }
  }
}

/**
 * CustomException 클래스에서 Static 필드 값 파싱
 */
class StaticFiledParser {
  /**
   * HTTP_STATUS Static 필드 파싱
   */
  public static Optional<HttpStatus> parseHttpStatus(
      Class<?> exceptionClass
  ) {
    return parseTargetField(exceptionClass, "HTTP_STATUS")
        // HttpStatus 타입 필터링
        .filter(HttpStatus.class::isInstance)
        // HttpStatus 타입으로 캐스팅
        .map(HttpStatus.class::cast);
  }

  /**
   * DISPLAY_MESSAGE Static 필드 파싱
   */
  public static Optional<String> parseDisplayMessage(
      Class<?> exceptionClass
  ) {
    return parseTargetField(exceptionClass, "DISPLAY_MESSAGE")
        // String 타입 필터링
        .filter(String.class::isInstance)
        // String 타입으로 캐스팅
        .map(String.class::cast)
        // Description Line 생성
        .map(text -> "- " + text);
  }

  /**
   * Exception 클래스에서 타겟 Static 필드 값 파싱
   */
  public static Optional<Object> parseTargetField(
      Class<?> exceptionClass,
      String targetFieldName
  ) {
    return Arrays
        // 모든 필드 가져오기
        .stream(exceptionClass.getFields())
        // 필드 이름 필터링
        .filter(field -> field.getName().equals(targetFieldName))
        // 첫 번째 필드 가져오기
        .findFirst()
        // 필드 값 가져오기
        .flatMap(field -> {
          try {
            return Optional.ofNullable(field.get(null));
          } catch (IllegalAccessException ignored) {
            return Optional.empty();
          }
        });
  }
}