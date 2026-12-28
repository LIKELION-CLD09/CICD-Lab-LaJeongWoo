package la.owl.internal_reservation.admin_api.resource.search;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;

import la.owl.internal_reservation.admin_api.resource.search.dto.ResourceDto;
import la.owl.internal_reservation.admin_api.resource.search.dto.ResourceSearchInput;
import la.owl.internal_reservation.core.domain.resource.models.QResource;
import la.owl.internal_reservation.core.domain.resource.models.Resource;
import la.owl.internal_reservation.core.global.sort.Sort;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class AdminResourceSearchDao {
  private final JPAQueryFactory queryFactory;

  private final QResource qResource = QResource.resource;

  /**
   * 자원 검색
   */
  public List<ResourceDto> search(
      Pageable pageable,
      ResourceSearchInput input
  ) {
    List<Resource> resources = queryFactory
        .selectFrom(qResource)
        .where(buildWhere(input))
        .orderBy(buildOrderBy(input.getSort()))
        .offset(pageable.getOffset())
        .limit(pageable.getPageSize())
        .fetch();

    return resources.stream()
        .map(ResourceDto::fromEntity)
        .toList();
  }

  /**
   * 자원 검색 총 개수
   */
  public Long count(ResourceSearchInput input) {
    Long total = queryFactory
        .select(qResource.count())
        .from(qResource)
        .where(buildWhere(input))
        .fetchOne();

    if (total == null) {
      return 0L;
    }

    return total;
  }

  private BooleanBuilder buildWhere(ResourceSearchInput input) {
    BooleanBuilder where = new BooleanBuilder();

    // 삭제되지 않은 자원만 조회
    where.and(qResource.deletedAt.isNull());

    // id 있는 경우
    if (input.getId() != null) {
      where.and(qResource.id.eq(input.getId()));
    }

    // keyword 있는 경우
    if (StringUtils.isNotBlank(input.getKeyword())) {
      String trim = input.getKeyword().trim();
      BooleanExpression titleContains = qResource.title.contains(trim);
      BooleanExpression descriptionContains = qResource.description.contains(trim);
      BooleanExpression locationContains = qResource.location.contains(trim);

      BooleanExpression equipmentModelNameContains = qResource.equipmentInfo.modelName.contains(trim);
      BooleanExpression equipmentAssetTagContains = qResource.equipmentInfo.assetTag.contains(trim);

      where.and(
          titleContains
              .or(descriptionContains)
              .or(locationContains)
              .or(equipmentModelNameContains)
              .or(equipmentAssetTagContains)
      );
    }

    // 자원 타입
    if (input.getType() != null) {
      where.and(qResource.type.eq(input.getType()));
    }

    // 자원 상태
    if (input.getStatus() != null) {
      where.and(qResource.status.eq(input.getStatus()));
    }

    // 최소 수용 인원
    if (input.getMinCapacity() != null) {
      where.and(qResource.roomInfo.capacity.goe(input.getMinCapacity()));
    }

    return where;
  }

  private OrderSpecifier<?> buildOrderBy(Sort sort) {
    if (sort == null || sort.isEmpty()) {
      return qResource.createdAt.desc();
    }

    boolean isAscending = sort.isAscending();

    return switch (sort.getColumnKey()) {
      case "createdAt" -> isAscending
          ? qResource.createdAt.asc()
          : qResource.createdAt.desc();
      case "updatedAt" -> isAscending
          ? qResource.updatedAt.asc()
          : qResource.updatedAt.desc();
      default -> qResource.createdAt.desc();
    };
  }
}