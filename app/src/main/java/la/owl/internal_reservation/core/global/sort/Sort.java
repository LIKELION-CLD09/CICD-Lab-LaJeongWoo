package la.owl.internal_reservation.core.global.sort;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 정렬 옵션
 */
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Sort {
  @Schema(description = "컬럼 키", example = "createdAt")
  private String columnKey = "createdAt";

  @Schema(description = "정렬 방향", example = "ASC")
  private SortDirection direction = SortDirection.ASC;

  @AssertTrue(message = "columnKey와 direction을 함께 지정하거나 모두 비워야 합니다")
  public boolean isSortCompleteOrEmpty() {
    boolean hasColumnKey = hasColumnKey();
    boolean hasDirection = direction != null;

    return hasColumnKey == hasDirection;
  }

  /**
   * 정렬 조건이 비어 있는지 여부
   */
  public boolean isEmpty() {
    return !hasColumnKey() && direction == null;
  }

  private boolean hasColumnKey() {
    return columnKey != null && !columnKey.isBlank();
  }

  /**
   * 정렬 방향이 오름차순인지 여부
   */
  public boolean isAscending() {
    return direction == SortDirection.ASC;
  }
}