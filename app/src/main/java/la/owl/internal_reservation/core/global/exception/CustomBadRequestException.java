package la.owl.internal_reservation.core.global.exception;

import org.springframework.http.HttpStatus;

public class CustomBadRequestException extends BaseException {
  public CustomBadRequestException() {
    super(
        "BAD_REQUEST",
        HttpStatus.BAD_REQUEST,
        "Bad Request"
    );
  }

  public CustomBadRequestException(String message) {
    super(
        "BAD_REQUEST",
        HttpStatus.BAD_REQUEST,
        message
    );
  }
}