package la.owl.internal_reservation.admin_api.equipment.register.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class EquipmentRegisterInput {
  @Schema(description = "제목", example = "노트북 대여")
  @NotBlank
  private String title;

  @Schema(description = "설명", example = "노트북 대여는 본관 1층 노트북 대여실에서 가능합니다.")
  @NotBlank
  private String description;

  @Schema(description = "위치", example = "장비 보관실")
  @NotBlank
  private String location;

  @Schema(description = "장비 분류", example = "노트북")
  @NotBlank
  private String category;

  @Schema(description = "모델명", example = "ThinkPad X1")
  @NotBlank
  private String modelName;

  @Schema(description = "관리/시리얼 번호", example = "IT-2024-001")
  @NotBlank
  private String assetTag;
}