package la.owl.internal_reservation.api.reservation.search;

import java.util.List;
import java.util.UUID;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import la.owl.internal_reservation.api.reservation.search.dto.ReservationDto;
import la.owl.internal_reservation.api.reservation.search.dto.ReservationSearchInput;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;
import la.owl.internal_reservation.core.global.http.swagger.SwaggerSecurityConst;
import la.owl.internal_reservation.core.global.pagination.offset.OffsetPage;
import la.owl.internal_reservation.core.global.security.auth_user.AuthUserId;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = SwaggerSecurityConst.BEARER_AUTH)
@Tag(name = "Reservation")
@RestController
@RequiredArgsConstructor
public class ReservationSearchController {
  private final ReservationSearchDao reservationSearchDao;

  @Operation(summary = "예약 검색")
  @GetMapping("/api/v1/reservations")
  public CustomResponseEntity<OffsetPage<List<ReservationDto>>> search(
      @AuthUserId
      UUID memberId,
      
      @Valid
      @ParameterObject
      ReservationSearchInput input
  ) {
    PageRequest pageable = PageRequest.of(
        input.getPage(),
        input.getSize()
    );

    return CustomResponseEntity.ok(
        OffsetPage.create(
            pageable,
            reservationSearchDao.search(pageable, input, memberId),
            reservationSearchDao.count(input, memberId)
        )
    );
  }
}