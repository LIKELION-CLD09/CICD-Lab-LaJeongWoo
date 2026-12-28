package la.owl.internal_reservation.core.domain.resource;

import org.springframework.http.HttpStatus;

import la.owl.internal_reservation.core.global.exception.BaseException;

public class ResourceExceptions {
  public static class ResourceNotFoundException extends BaseException {
    public static final String CODE = "RESOURCE_NOT_FOUND";
    public static final String MESSAGE = "자원 없음";
    public static final HttpStatus HTTP_STATUS = HttpStatus.NOT_FOUND;

    public ResourceNotFoundException() {
      super(
          CODE,
          HTTP_STATUS,
          MESSAGE
      );
    }
  }

  public static class ResourceTypeMismatchException extends BaseException {
    public static final String CODE = "RESOURCE_TYPE_MISMATCH";
    public static final String MESSAGE = "자원 유형이 일치하지 않음";
    public static final HttpStatus HTTP_STATUS = HttpStatus.BAD_REQUEST;

    public ResourceTypeMismatchException() {
      super(
          CODE,
          HTTP_STATUS,
          MESSAGE
      );
    }
  }

  public static class UnavailableException extends BaseException {
    public static final String CODE = "RESOURCE_UNAVAILABLE";
    public static final String MESSAGE = "사용 불가";
    public static final HttpStatus HTTP_STATUS = HttpStatus.BAD_REQUEST;

    public UnavailableException() {
      super(CODE, HTTP_STATUS, MESSAGE);
    }
  }
}