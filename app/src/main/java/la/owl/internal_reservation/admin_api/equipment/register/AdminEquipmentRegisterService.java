package la.owl.internal_reservation.admin_api.equipment.register;

import java.util.UUID;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import la.owl.internal_reservation.admin_api.equipment.register.dto.EquipmentRegisterInput;
import la.owl.internal_reservation.core.domain.resource.ResourceRepo;
import la.owl.internal_reservation.core.domain.resource.models.EquipmentInfo;
import la.owl.internal_reservation.core.domain.resource.models.Resource;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminEquipmentRegisterService {
  private final ResourceRepo resourceRepo;

  /**
   * 공용 장비 등록
   */
  @Transactional
  public UUID registerEquipment(EquipmentRegisterInput input) {
    EquipmentInfo equipmentInfo = EquipmentInfo.create(
        input.getCategory(),
        input.getModelName(),
        input.getAssetTag()
    );

    Resource resource = Resource.createEquipment(
        input.getTitle(),
        input.getDescription(),
        input.getLocation(),
        equipmentInfo
    );

    return resourceRepo.save(resource).getId();
  }
}