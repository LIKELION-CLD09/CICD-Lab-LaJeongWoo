package la.owl.internal_reservation.admin_api.resource.remove;

import java.util.UUID;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import la.owl.internal_reservation.core.domain.resource.ResourceExceptions;
import la.owl.internal_reservation.core.domain.resource.ResourceRepo;
import la.owl.internal_reservation.core.domain.resource.models.Resource;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminResourceRemoveService {
  private final ResourceRepo resourceRepo;

  /**
   * 자원 삭제
   */
  @Transactional
  public UUID removeResource(UUID resourceId) {
    Resource resource = resourceRepo.findById(resourceId)
        .orElseThrow(ResourceExceptions.ResourceNotFoundException::new);

    resource.softDelete();
    resourceRepo.save(resource);

    return resource.getId();
  }
}