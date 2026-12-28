package la.owl.internal_reservation.admin_api.equipment.update.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import la.owl.internal_reservation.core.domain.resource.models.ResourceStatus;
import lombok.Getter;

@Getter
public class EquipmentUpdateInput {
  @Schema(description = "제목")
  @NotBlank
  private String title;

  @Schema(description = "설명")
  @NotBlank
  private String description;

  @Schema(description = "위치")
  @NotBlank
  private String location;

  @Schema(description = "사용 상태")
  @NotNull
  private ResourceStatus status;

  @Schema(description = "장비 분류")
  @NotBlank
  private String category;

  @Schema(description = "모델명")
  @NotBlank
  private String modelName;

  @Schema(description = "관리/시리얼 번호")
  @NotBlank
  private String assetTag;
}