package la.owl.internal_reservation.api.reservation.search;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.jpa.impl.JPAQueryFactory;

import la.owl.internal_reservation.api.reservation.search.dto.ReservationDto;
import la.owl.internal_reservation.api.reservation.search.dto.ReservationSearchInput;
import la.owl.internal_reservation.core.domain.reservation.models.QReservation;
import la.owl.internal_reservation.core.domain.reservation.models.Reservation;
import la.owl.internal_reservation.core.global.sort.Sort;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class ReservationSearchDao {
  private final JPAQueryFactory queryFactory;

  private final QReservation qReservation = QReservation.reservation;

  /**
   * 예약 검색
   */
  public List<ReservationDto> search(
      Pageable pageable,
      ReservationSearchInput input,
      UUID memberId
  ) {
    List<Reservation> reservations = queryFactory
        .selectFrom(qReservation)
        .where(buildWhere(input, memberId))
        .orderBy(buildOrderBy(input.getSort()))
        .offset(pageable.getOffset())
        .limit(pageable.getPageSize())
        .fetch();

    return reservations.stream()
        .map(reservation -> ReservationDto.fromEntity(
            reservation,
            reservation.isOwner(memberId)
        )
        )
        .toList();
  }

  /**
   * 예약 검색 총 개수
   */
  public Long count(
      ReservationSearchInput input,
      UUID memberId
  ) {
    Long total = queryFactory
        .select(qReservation.count())
        .from(qReservation)
        .where(buildWhere(input, memberId))
        .fetchOne();

    if (total == null) {
      return 0L;
    }

    return total;
  }

  private BooleanBuilder buildWhere(
      ReservationSearchInput input,
      UUID memberId
  ) {
    BooleanBuilder where = new BooleanBuilder();

    // 삭제되지 않은 예약만 조회
    where.and(qReservation.deletedAt.isNull());

    {
      // 본인 예약 조회 여부
      boolean isApplyMine = Boolean.TRUE.equals(input.getIsMine());
      // 본인 제외 예약 조회 여부
      boolean isApplyNotMine = Boolean.FALSE.equals(input.getIsMine());

      if (isApplyMine) {
        where.and(qReservation.reservator.id.eq(memberId));
      } else if (isApplyNotMine) {
        where.and(qReservation.reservator.id.ne(memberId));
      }
    }

    // 예약 ID 조회
    if (input.getId() != null) {
      where.and(qReservation.id.eq(input.getId()));
    }

    // 예약 상태 조회
    if (input.getStatus() != null) {
      where.and(qReservation.status.eq(input.getStatus()));
    }

    // 예약 시작 일시 범위
    if (input.getStartAtFrom() != null) {
      where.and(qReservation.startAt.goe(input.getStartAtFrom()));
    }
    if (input.getStartAtTo() != null) {
      where.and(qReservation.startAt.loe(input.getStartAtTo()));
    }

    // 예약 종료 일시 범위
    if (input.getEndAtFrom() != null) {
      where.and(qReservation.endAt.goe(input.getEndAtFrom()));
    }
    if (input.getEndAtTo() != null) {
      where.and(qReservation.endAt.loe(input.getEndAtTo()));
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