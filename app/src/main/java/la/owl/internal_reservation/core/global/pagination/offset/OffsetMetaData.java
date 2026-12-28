package la.owl.internal_reservation.core.global.pagination.offset;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OffsetMetaData {
  @NotNull
  @Schema(description = "오프셋")
  private final Long offset;

  @NotNull
  @Schema(description = "페이지 크기")
  private final int pageSize;

  @NotNull
  @Schema(description = "페이지 번호")
  private final int pageNumber;

  @NotNull
  @Schema(description = "아이템 개수")
  private final int itemCount;

  @NotNull
  @Schema(description = "총 아이템 개수")
  private final Long totalItemCount;

  @NotNull
  @Schema(description = "총 페이지 개수")
  private final int totalPageCount;

  @NotNull
  @Schema(description = "첫 페이지 여부")
  private final boolean isFirst;

  @NotNull
  @Schema(description = "마지막 페이지 여부")
  private final boolean isLast;

  public static <T> OffsetMetaData create(Page<T> page) {
    Pageable pageable = page.getPageable();

    return new OffsetMetaData(
        pageable.getOffset(),
        pageable.getPageSize(),
        pageable.getPageNumber(),
        page.getNumberOfElements(),
        page.getTotalElements(),
        page.getTotalPages(),
        page.isFirst(),
        page.isLast()
    );
  }
}
