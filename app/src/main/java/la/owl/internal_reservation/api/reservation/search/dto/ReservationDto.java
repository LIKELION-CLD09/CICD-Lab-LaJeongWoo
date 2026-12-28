package la.owl.internal_reservation.api.reservation.search.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import org.jspecify.annotations.Nullable;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import la.owl.internal_reservation.api.resource.search.dto.ResourceDto;
import la.owl.internal_reservation.core.domain.reservation.models.Reservation;
import la.owl.internal_reservation.core.domain.reservation.models.ReservationStatus;
import lombok.Data;

@Data
public class ReservationDto {
  @Schema(
      description = "예약 ID",
      example = "123e4567-e89b-12d3-a456-426614174000"
  )
  @NotNull
  private UUID id;

  @Schema(
      description = "자원 정보",
      example = "ResourceDto"
  )
  @NotNull
  private ResourceDto resource;

  @Schema(
      description = "예약 시작 일시",
      example = "2026-01-01T10:00:00"
  )
  @NotNull
  private LocalDateTime startAt;

  @Schema(
      description = "예약 종료 일시",
      example = "2026-01-01T11:00:00"
  )
  @NotNull
  private LocalDateTime endAt;

  @Schema(
      description = "예약 상태",
      example = "PENDING"
  )
  @NotNull
  private ReservationStatus status;

  @Schema(
      description = "예약 거절 이유",
      example = "회의 취소"
  )
  @Nullable
  private String rejectionReason;

  @Schema(
      description = "예약 정보",
      example = "ReservationPublicInfoDto"
  )
  @Nullable
  private ReservationPublicInfoDto publicInfo;

  @Schema(
      description = "생성 일시",
      example = "2026-01-01T00:00:00"
  )
  @NotNull
  private LocalDateTime createdAt;

  @Schema(
      description = "수정 일시",
      example = "2026-01-01T00:00:00"
  )
  @NotNull
  private LocalDateTime updatedAt;

  public static ReservationDto fromEntity(
      Reservation reservation,
      boolean isIncludePublicInfo
  ) {
    ReservationDto dto = new ReservationDto();
    dto.setId(reservation.getId());
    dto.setResource(ResourceDto.fromEntity(reservation.getResource()));
    dto.setStartAt(reservation.getStartAt());
    dto.setEndAt(reservation.getEndAt());
    dto.setStatus(reservation.getStatus());
    dto.setRejectionReason(reservation.getRejectionReason());
    if (isIncludePublicInfo) {
      dto.setPublicInfo(ReservationPublicInfoDto.fromEntity(reservation));
    }
    dto.setCreatedAt(reservation.getCreatedAt());
    dto.setUpdatedAt(reservation.getUpdatedAt());

    return dto;
  }
}

@Data
class ReservationPublicInfoDto {
  @Schema(
      description = "예약자 ID",
      example = "123e4567-e89b-12d3-a456-426614174000"
  )
  @NotNull
  private UUID reservatorId;

  @Schema(
      description = "예약자 이름",
      example = "홍길동"
  )
  @NotBlank
  private String reservatorName;

  @Schema(
      description = "예약 목적",
      example = "회의"
  )
  @NotBlank
  private String purpose;

  public static ReservationPublicInfoDto fromEntity(Reservation reservation) {
    ReservationPublicInfoDto dto = new ReservationPublicInfoDto();
    dto.setReservatorId(reservation.getReservator().getId());
    dto.setReservatorName(reservation.getReservatorName());
    dto.setPurpose(reservation.getPurpose());

    return dto;
  }

}