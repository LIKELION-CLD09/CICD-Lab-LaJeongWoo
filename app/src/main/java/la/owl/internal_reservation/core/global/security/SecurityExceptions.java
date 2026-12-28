package la.owl.internal_reservation.core.global.security;

import org.springframework.http.HttpStatus;

import la.owl.internal_reservation.core.global.exception.BaseException;

public class SecurityExceptions {
  public static class ExpiredSecurityTokenException extends BaseException {
    public ExpiredSecurityTokenException() {
      super(
          "EXPIRED_TOKEN",
          HttpStatus.UNAUTHORIZED,
          "Expired token"
      );
    }
  }

  public static class UnauthorizedException extends BaseException {
    public UnauthorizedException() {
      super(
          "UNAUTHORIZED",
          HttpStatus.UNAUTHORIZED,
          "Unauthorized"
      );
    }
  }

  public static class ForbiddenException extends BaseException {
    public ForbiddenException() {
      super(
          "FORBIDDEN",
          HttpStatus.FORBIDDEN,
          "Forbidden"
      );
    }
  }
}
