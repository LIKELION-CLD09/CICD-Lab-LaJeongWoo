package la.owl.internal_reservation.core.global.exception;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class BaseException extends RuntimeException {
  private final String code;
  private final HttpStatus httpStatus;
  private final String message;
}
