package la.owl.internal_reservation.admin_api.room.update;

import java.util.UUID;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import la.owl.internal_reservation.admin_api.room.update.dto.RoomUpdateInput;
import la.owl.internal_reservation.core.domain.resource.ResourceExceptions;
import la.owl.internal_reservation.core.domain.resource.ResourceRepo;
import la.owl.internal_reservation.core.domain.resource.models.Resource;
import la.owl.internal_reservation.core.domain.resource.models.RoomInfo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminRoomUpdateService {
  private final ResourceRepo resourceRepo;

  /**
   * 회의실 수정
   */
  @Transactional
  public UUID updateRoom(
      UUID resourceId,
      RoomUpdateInput input
  ) {
    Resource resource = resourceRepo.findById(resourceId)
        .orElseThrow(ResourceExceptions.ResourceNotFoundException::new);

    if (!resource.isRoom()) {
      throw new ResourceExceptions.ResourceTypeMismatchException();
    }

    resource.updateRoom(
        input.getTitle(),
        input.getDescription(),
        input.getLocation(),
        input.getStatus(),
        RoomInfo.create(
            input.getCapacity(),
            input.getAmenities()
        )
    );

    return resourceRepo.save(resource).getId();
  }
}