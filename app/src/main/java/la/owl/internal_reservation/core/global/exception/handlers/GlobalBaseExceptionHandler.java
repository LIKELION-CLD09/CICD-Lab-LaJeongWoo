package la.owl.internal_reservation.core.global.exception.handlers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import la.owl.internal_reservation.core.global.exception.BaseException;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;

@RestControllerAdvice
public class GlobalBaseExceptionHandler {
  /**
   * BaseException 처리
   */
  @ExceptionHandler(BaseException.class)
  public ResponseEntity<CustomResponseEntity<?>> handle(BaseException e) {
    return ResponseEntity
        .status(e.getHttpStatus())
        .body(
            CustomResponseEntity.builder()
                .code(e.getCode())
                .message(e.getMessage())
                .build()
        );
  }
}