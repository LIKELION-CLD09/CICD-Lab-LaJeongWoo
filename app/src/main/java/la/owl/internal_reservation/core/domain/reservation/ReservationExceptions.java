package la.owl.internal_reservation.core.domain.reservation;

import org.springframework.http.HttpStatus;

import la.owl.internal_reservation.core.global.exception.BaseException;

public class ReservationExceptions {
  public static class TimeNotValidException extends BaseException {
    public static final String CODE = "RESERVATION_TIME_NOT_VALID";
    public static final String MESSAGE = "유효하지 않은 예약 시간";
    public static final String DISPLAY_MESSAGE = CODE + " : " + MESSAGE;
    public static final HttpStatus HTTP_STATUS = HttpStatus.BAD_REQUEST;

    public TimeNotValidException() {
      super(
          CODE,
          HTTP_STATUS,
          MESSAGE
      );
    }

    public TimeNotValidException(String message) {
      super(CODE, HTTP_STATUS, message);
    }
  }

  public static class NotFoundException extends BaseException {
    public static final String CODE = "RESERVATION_NOT_FOUND";
    public static final String MESSAGE = "예약 없음";
    public static final String DISPLAY_MESSAGE = CODE + " : " + MESSAGE;
    public static final HttpStatus HTTP_STATUS = HttpStatus.NOT_FOUND;

    public NotFoundException() {
      super(CODE, HTTP_STATUS, MESSAGE);
    }
  }

  public static class CancelNotAllowedException extends BaseException {
    public static final String CODE = "RESERVATION_CANCEL_NOT_ALLOWED";
    public static final String MESSAGE = "취소 불가능 상태";
    public static final String DISPLAY_MESSAGE = CODE + " : " + MESSAGE;
    public static final HttpStatus HTTP_STATUS = HttpStatus.BAD_REQUEST;

    public CancelNotAllowedException() {
      super(CODE, HTTP_STATUS, MESSAGE);
    }
  }

  public static class StatusUpdateNotAllowedException extends BaseException {
    public static final String CODE = "RESERVATION_STATUS_UPDATE_NOT_ALLOWED";
    public static final String MESSAGE = "상태 변경 불가";
    public static final String DISPLAY_MESSAGE = CODE + " : " + MESSAGE;
    public static final HttpStatus HTTP_STATUS = HttpStatus.BAD_REQUEST;

    public StatusUpdateNotAllowedException() {
      super(CODE, HTTP_STATUS, MESSAGE);
    }
  }
}