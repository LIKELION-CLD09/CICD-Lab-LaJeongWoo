package la.owl.internal_reservation.core.global.sort;

import java.text.ParseException;

import org.apache.commons.lang3.StringUtils;

/**
 * 정렬 방향
 */
public enum SortDirection {
  ASC,
  DESC;

  private static final String INVALID_FORMAT_MESSAGE = //
      "유효하지 않은 정렬 옵션. columnKey:direction 형식으로 입력 필요.";

  /**
   * 문자열에서 정렬 방향 추출, 대소문자 무시
   */
  public static SortDirection parseOrThrow(String raw) throws ParseException {
    if (StringUtils.isBlank(raw)) {
      throw new ParseException(INVALID_FORMAT_MESSAGE, 0);
    }

    String normalized = raw.trim().toUpperCase();

    return switch (normalized) {
      case "ASC" -> ASC;
      case "DESC" -> DESC;
      default -> throw new ParseException(INVALID_FORMAT_MESSAGE, 0);
    };
  }
}
