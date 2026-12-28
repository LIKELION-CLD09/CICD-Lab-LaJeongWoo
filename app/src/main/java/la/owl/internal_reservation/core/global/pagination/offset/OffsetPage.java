package la.owl.internal_reservation.core.global.pagination.offset;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OffsetPage<T> {
  @NotNull
  @Schema(description = "메타 데이터")
  private final OffsetMetaData metaData;

  @Nullable
  @Schema(description = "데이터")
  private final T items;

  public static <T> OffsetPage<List<T>> create(Page<T> page) {
    return new OffsetPage<>(
        OffsetMetaData.create(page),
        page.getContent()
    );
  }

  public static <T> OffsetPage<List<T>> create(
      PageRequest pageable,
      List<T> items,
      Long totalItemCount
  ) {
    Page<T> page = new PageImpl<>(
        items,
        pageable,
        totalItemCount
    );

    return create(page);
  }
}
