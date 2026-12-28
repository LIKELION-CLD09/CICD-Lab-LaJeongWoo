package la.owl.internal_reservation.core.global.http.swagger.api_exception;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import la.owl.internal_reservation.core.global.exception.BaseException;

/**
 * 컨트롤러 메서드에 선언할 API 예외 타입 목록.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface CustomApiExceptions {
  Class<? extends BaseException>[] value();
}
