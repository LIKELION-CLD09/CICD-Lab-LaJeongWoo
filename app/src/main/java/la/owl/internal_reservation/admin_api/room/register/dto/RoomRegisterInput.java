package la.owl.internal_reservation.admin_api.room.register.dto;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class RoomRegisterInput {
  @Schema(description = "제목", example = "본관 3층 회의실 A")
  @NotBlank
  private String title;

  @Schema(description = "설명", example = "본관 3층 회의실 A는 본관 3층에 위치하며, 회의실 A는 12인 회의실입니다.")
  @NotBlank
  private String description;

  @Schema(description = "위치", example = "본관 3층")
  @NotBlank
  private String location;

  @Schema(description = "수용 인원", example = "12")
  @Min(1)
  @NotNull
  private Long capacity;

  @Schema(description = "비품 목록", example = "[\"프로젝터\", \"화이트보드\"]")
  @NotEmpty
  private List<String> amenities;
}