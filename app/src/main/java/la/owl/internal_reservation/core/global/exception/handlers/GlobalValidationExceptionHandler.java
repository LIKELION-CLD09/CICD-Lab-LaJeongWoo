package la.owl.internal_reservation.core.global.exception.handlers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import la.owl.internal_reservation.core.global.http.CustomResponseEntity;

/**
 * @Valid 실패 시 필드별 오류
 */
record FieldError(
    String field,
    Object value,
    String reason
) {
}

@RestControllerAdvice
public class GlobalValidationExceptionHandler {
  /**
   * Validation Exception 처리
   */
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<CustomResponseEntity<List<FieldError>>> handle(
      MethodArgumentNotValidException e
  ) {
    List<FieldError> fieldErrors = extractFieldErrors(e);
    List<FieldError> resultErrors = fieldErrors.isEmpty()
        ? extractAllErrors(e)
        : fieldErrors;

    var body = CustomResponseEntity.<List<FieldError>>builder()
        .code("VALIDATION_ERROR")
        .message("Invalid request")
        .data(resultErrors)
        .build();

    return ResponseEntity
        .status(HttpStatus.BAD_REQUEST)
        .body(body);
  }

  /**
   * fieldErrors 추출
   */
  private List<FieldError> extractFieldErrors(MethodArgumentNotValidException e) {
    return e.getBindingResult()
        .getFieldErrors()
        .stream()
        .map(fieldError -> new FieldError(
            fieldError.getField(),
            fieldError.getRejectedValue(),
            fieldError.getDefaultMessage()
        ))
        .collect(Collectors.toList());
  }

  /**
   * allErrors 추출
   */
  private List<FieldError> extractAllErrors(MethodArgumentNotValidException e) {
    return e.getAllErrors()
        .stream()
        .map(error -> {
          String defaultMessage = error.getDefaultMessage();
          if (defaultMessage == null) {
            return null;
          }
          if (!defaultMessage.contains(":")) {
            return null;
          }

          String[] parts = defaultMessage.split(":", 2);
          String reason = parts[0].trim();
          String field = parts[1].trim();

          return new FieldError(field, null, reason);
        })
        .collect(Collectors.toList());
  }
}