package la.owl.internal_reservation.admin_api.equipment.update;

import java.util.UUID;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import la.owl.internal_reservation.admin_api.equipment.update.dto.EquipmentUpdateInput;
import la.owl.internal_reservation.core.domain.resource.ResourceExceptions;
import la.owl.internal_reservation.core.domain.resource.ResourceRepo;
import la.owl.internal_reservation.core.domain.resource.models.EquipmentInfo;
import la.owl.internal_reservation.core.domain.resource.models.Resource;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminEquipmentUpdateService {
  private final ResourceRepo resourceRepo;

  /**
   * 공용 장비 수정
   */
  @Transactional
  public UUID updateEquipment(
      UUID resourceId,
      EquipmentUpdateInput input
  ) {
    Resource resource = resourceRepo.findById(resourceId)
        .orElseThrow(ResourceExceptions.ResourceNotFoundException::new);

    if (!resource.isEquipment()) {
      throw new ResourceExceptions.ResourceTypeMismatchException();
    }

    resource.updateEquipment(
        input.getTitle(),
        input.getDescription(),
        input.getLocation(),
        input.getStatus(),
        EquipmentInfo.create(
            input.getCategory(),
            input.getModelName(),
            input.getAssetTag()
        )
    );

    return resourceRepo.save(resource).getId();
  }
}