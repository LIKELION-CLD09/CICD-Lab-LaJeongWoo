package la.owl.internal_reservation.admin_api.resource.search;

import java.util.List;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import la.owl.internal_reservation.admin_api.resource.search.dto.ResourceDto;
import la.owl.internal_reservation.admin_api.resource.search.dto.ResourceSearchInput;
import la.owl.internal_reservation.core.global.http.CustomResponseEntity;
import la.owl.internal_reservation.core.global.security.authorization.AdminAuthorized;
import la.owl.internal_reservation.core.global.http.swagger.SwaggerSecurityConst;
import la.owl.internal_reservation.core.global.pagination.offset.OffsetPage;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = SwaggerSecurityConst.BEARER_AUTH)
@Tag(name = "Resource")
@RestController
@RequiredArgsConstructor
@AdminAuthorized
public class AdminResourceSearchController {
  private final AdminResourceSearchDao resourceSearchDao;

  @Operation(summary = "자원 검색")
  @GetMapping("/admin-api/v1/resources")
  public CustomResponseEntity<OffsetPage<List<ResourceDto>>> search(
      @Valid
      @ParameterObject
      ResourceSearchInput input
  ) {
    PageRequest pageable = PageRequest.of(
        input.getPage(),
        input.getSize()
    );

    return CustomResponseEntity.ok(
        OffsetPage.create(
            pageable,
            resourceSearchDao.search(pageable, input),
            resourceSearchDao.count(input)
        )
    );
  }
}