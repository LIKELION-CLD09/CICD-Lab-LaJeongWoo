package la.owl.internal_reservation.admin_api.reservation.search;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.jpa.impl.JPAQueryFactory;

import la.owl.internal_reservation.admin_api.reservation.search.dto.ReservationDto;
import la.owl.internal_reservation.admin_api.reservation.search.dto.ReservationSearchInput;
import la.owl.internal_reservation.core.domain.reservation.models.QReservation;
import la.owl.internal_reservation.core.domain.reservation.models.Reservation;
import la.owl.internal_reservation.core.global.sort.Sort;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class AdminReservationSearchDao {
  private final JPAQueryFactory queryFactory;

  private final QReservation qReservation = QReservation.reservation;

  /**
   * 예약 검색
   */
  public List<ReservationDto> search(
      Pageable pageable,
      ReservationSearchInput input
  ) {
    List<Reservation> reservations = queryFactory
        .selectFrom(qReservation)
        .where(buildWhere(input))
        .orderBy(buildOrderBy(input.getSort()))
        .offset(pageable.getOffset())
        .limit(pageable.getPageSize())
        .fetch();

    return reservations.stream()
        .map(ReservationDto::fromEntity)
        .toList();
  }

  /**
   * 예약 검색 총 개수
   */
  public Long count(ReservationSearchInput input) {
    Long total = queryFactory
        .select(qReservation.count())
        .from(qReservation)
        .where(buildWhere(input))
        .fetchOne();

    if (total == null) {
      return 0L;
    }

    return total;
  }

  private BooleanBuilder buildWhere(ReservationSearchInput input) {
    BooleanBuilder where = new BooleanBuilder();

    // 삭제되지 않은 예약만 조회
    where.and(qReservation.deletedAt.isNull());

    // 예약 ID 조회
    if (input.getId() != null) {
      where.and(qReservation.id.eq(input.getId()));
    }

    // 예약 상태 조회
    if (input.getStatus() != null) {
      where.and(qReservation.status.eq(input.getStatus()));
    }

    // 예약 일자 조회
    if (input.getReservationDate() != null) {
      LocalDateTime dayStart = input.getReservationDate().atStartOfDay();
      LocalDateTime dayEnd = input.getReservationDate().plusDays(1).atStartOfDay();

      where.and(qReservation.startAt.lt(dayEnd));
      where.and(qReservation.endAt.gt(dayStart));
    }

    return where;
  }

  private OrderSpecifier<?> buildOrderBy(Sort sort) {
    if (sort == null || sort.isEmpty()) {
      return qReservation.createdAt.desc();
    }

    boolean isAscending = sort.isAscending();

    return switch (sort.getColumnKey()) {
      case "createdAt" -> isAscending
          ? qReservation.createdAt.asc()
          : qReservation.createdAt.desc();
      case "updatedAt" -> isAscending
          ? qReservation.updatedAt.asc()
          : qReservation.updatedAt.desc();
      case "startAt" -> isAscending
          ? qReservation.startAt.asc()
          : qReservation.startAt.desc();
      case "endAt" -> isAscending
          ? qReservation.endAt.asc()
          : qReservation.endAt.desc();
      default -> qReservation.createdAt.desc();
    };
  }
}