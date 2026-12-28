package la.owl.internal_reservation.api.resource.search.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import la.owl.internal_reservation.core.domain.resource.models.EquipmentInfo;
import la.owl.internal_reservation.core.domain.resource.models.Resource;
import la.owl.internal_reservation.core.domain.resource.models.ResourceStatus;
import la.owl.internal_reservation.core.domain.resource.models.ResourceType;
import la.owl.internal_reservation.core.domain.resource.models.RoomInfo;
import lombok.Data;

@Data
public class ResourceDto {
  @Schema(
      description = "자원 ID",
      example = "123e4567-e89b-12d3-a456-426614174000"
  )
  @NotNull
  private UUID id;

  @Schema(
      description = "자원 유형",
      example = "ROOM"
  )
  @NotNull
  private ResourceType type;

  @Schema(
      description = "자원 제목",
      example = "본관 3층 회의실 A"
  )
  @NotNull
  private String title;

  @Schema(
      description = "자원 설명",
      example = "본관 3층 회의실 A는 본관 3층에 위치하며, 회의실 A는 12인 회의실입니다."
  )
  @NotNull
  private String description;

  @Schema(
      description = "자원 위치",
      example = "본관 3층"
  )
  @NotNull
  private String location;

  @Schema(
      description = "자원 사용 상태",
      example = "AVAILABLE"
  )
  @NotNull
  private ResourceStatus status;

  @Schema(description = "자원 회의실 정보")
  @Nullable
  private RoomInfoDto roomInfo;

  @Schema(description = "자원 공용 장비 정보")
  @Nullable
  private EquipmentInfoDto equipmentInfo;

  @Schema(description = "생성 일시", example = "2026-01-01T00:00:00Z")
  @NotNull
  private LocalDateTime createdAt;

  @Schema(description = "수정 일시", example = "2026-01-01T00:00:00Z")
  @NotNull
  private LocalDateTime updatedAt;

  public static ResourceDto fromEntity(Resource resource) {
    ResourceDto dto = new ResourceDto();
    dto.setId(resource.getId());
    dto.setType(resource.getType());
    dto.setTitle(resource.getTitle());
    dto.setDescription(resource.getDescription());
    dto.setLocation(resource.getLocation());
    dto.setStatus(resource.getStatus());
    dto.setCreatedAt(resource.getCreatedAt());
    dto.setUpdatedAt(resource.getUpdatedAt());

    if (resource.isRoom()) {
      dto.setRoomInfo(
          RoomInfoDto.fromEntity(resource.getRoomInfo())
      );
    } else if (resource.isEquipment()) {
      dto.setEquipmentInfo(
          EquipmentInfoDto.fromEntity(resource.getEquipmentInfo())
      );
    }

    return dto;
  }
}

@Data
class RoomInfoDto {
  @Schema(
      description = "자원 수용 인원",
      example = "12"
  )
  @NotNull
  private Long capacity;

  @Schema(description = "자원 비품 목록", example = "[\"프로젝터\", \"화이트보드\"]")
  @NotNull
  private List<String> amenities;

  public static RoomInfoDto fromEntity(RoomInfo roomInfo) {
    RoomInfoDto dto = new RoomInfoDto();
    dto.setCapacity(roomInfo.getCapacity());
    dto.setAmenities(roomInfo.getAmenities());

    return dto;
  }
}

@Data
class EquipmentInfoDto {
  @Schema(
      description = "자원 카테고리",
      example = "프로젝터"
  )
  @NotBlank
  private String category;

  @Schema(
      description = "자원 모델 이름",
      example = "삼성 프로젝터"
  )
  @NotBlank
  private String modelName;

  @Schema(
      description = "자원 자산 태그",
      example = "1234567890"
  )
  @NotBlank
  private String assetTag;

  public static EquipmentInfoDto fromEntity(EquipmentInfo equipmentInfo) {
    EquipmentInfoDto dto = new EquipmentInfoDto();
    dto.setCategory(equipmentInfo.getCategory());
    dto.setModelName(equipmentInfo.getModelName());
    dto.setAssetTag(equipmentInfo.getAssetTag());

    return dto;
  }
}