package la.owl.internal_reservation.admin_api.reservation.search.dto;

import java.time.LocalDate;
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
      description = "예약 일자 (해당 날짜와 겹치는 예약)",
      example = "2026-01-01"
  )
  @Nullable
  private LocalDate reservationDate;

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