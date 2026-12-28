package la.owl.internal_reservation.api.resource.search.dto;

import java.util.UUID;

import org.hibernate.validator.constraints.Range;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import la.owl.internal_reservation.core.domain.resource.models.ResourceStatus;
import la.owl.internal_reservation.core.domain.resource.models.ResourceType;
import la.owl.internal_reservation.core.global.sort.Sort;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResourceSearchInput {
  @Schema(description = "자원 ID", example = "123e4567-e89b-12d3-a456-426614174000")
  @Nullable
  private UUID id;

  @Schema(description = "검색어 (제목, 설명, 위치, 장비 모델명, 장비 태그)")
  @Nullable
  private String keyword;

  @Schema(description = "자원 타입", example = "ROOM")
  @Nullable
  private ResourceType type;

  @Schema(description = "자원 상태", example = "AVAILABLE")
  @Nullable
  private ResourceStatus status;

  @Schema(description = "최소 수용 인원 (이상, 회의실만 해당)", example = "8")
  @Min(1)
  @Nullable
  private Long minCapacity;

  @Schema(description = "페이지 번호", example = "0")
  @Range(min = 0, max = 9999)
  private int page = 0;

  @Schema(description = "페이지 크기", example = "20")
  @Range(min = 0, max = 100)
  private int size = 20;

  @Schema(description = "정렬 옵션 (createdAt, updatedAt)")
  @Valid
  @Nullable
  private Sort sort;
}