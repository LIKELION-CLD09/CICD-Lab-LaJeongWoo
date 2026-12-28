package la.owl.internal_reservation.core.domain.member;

import org.springframework.http.HttpStatus;

import la.owl.internal_reservation.core.global.exception.BaseException;

public class MemberExceptions {
  public static class EmailAlreadyExistsException extends BaseException {
    public static final String CODE = "MEMBER_EMAIL_ALREADY_EXISTS";
    public static final String MESSAGE = "이미 사용 중인 이메일";
    public static final String DISPLAY_MESSAGE = CODE + " : " + MESSAGE;
    public static final HttpStatus HTTP_STATUS = HttpStatus.BAD_REQUEST;

    public EmailAlreadyExistsException() {
      super(
          CODE,
          HTTP_STATUS,
          MESSAGE
      );
    }
  }

  public static class MemberNotFoundException extends BaseException {
    public static final String CODE = "MEMBER_NOT_FOUND";
    public static final String MESSAGE = "회원 없음";
    public static final String DISPLAY_MESSAGE = CODE + " : " + MESSAGE;
    public static final HttpStatus HTTP_STATUS = HttpStatus.NOT_FOUND;

    public MemberNotFoundException() {
      super(
          CODE,
          HTTP_STATUS,
          MESSAGE
      );
    }
  }
}
