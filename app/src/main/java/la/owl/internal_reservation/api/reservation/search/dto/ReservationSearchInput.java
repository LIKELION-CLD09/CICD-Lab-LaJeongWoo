package la.owl.internal_reservation.api.reservation.search.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.validator.constraints.Range;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import la.owl.internal_reservation.core.domain.reservation.models.ReservationStatus;
import la.owl.internal_reservation.core.global.sort.Sort;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReservationSearchInput {
  @Schema(
      description = "예약 ID",
      example = "123e4567-e89b-12d3-a456-426614174000"
  )
  @Nullable
  private UUID id;

  @Schema(
      description = "예약 상태",
      example = "PENDING"
  )
  @Nullable
  private ReservationStatus status;

  @Schema(
      description = "예약 시작 일시 범위 (이상)",
      example = "2026-01-01T10:00:00"
  )
  @Nullable
  private LocalDateTime startAtFrom;

  @Schema(
      description = "예약 시작 일시 범위 (이하)",
      example = "2026-01-01T12:00:00"
  )
  @Nullable
  private LocalDateTime startAtTo;

  @Schema(
      description = "예약 종료 일시 범위 (이상)",
      example = "2026-01-01T11:00:00"
  )
  @Nullable
  private LocalDateTime endAtFrom;

  @Schema(
      description = "예약 종료 일시 범위 (이하)",
      example = "2026-01-01T13:00:00"
  )
  @Nullable
  private LocalDateTime endAtTo;

  @Schema(
      description = "본인 예약 조회 (true: 본인 예약만 조회, false: 본인 제외 조회, null: 전체 조회)"
  )
  @Nullable
  private Boolean isMine = null;

  @Schema(description = "페이지 번호", example = "0")
  @Range(min = 0, max = 9999)
  private int page = 0;

  @Schema(description = "페이지 크기", example = "20")
  @Range(min = 0, max = 100)
  private int size = 20;

  @Schema(description = "정렬 옵션 (createdAt, updatedAt, startAt, endAt)")
  @Valid
  @Nullable
  private Sort sort;
}