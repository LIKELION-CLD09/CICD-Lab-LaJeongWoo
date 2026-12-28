package la.owl.internal_reservation.admin_api.room.register;

import java.util.UUID;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import la.owl.internal_reservation.admin_api.room.register.dto.RoomRegisterInput;
import la.owl.internal_reservation.core.domain.resource.ResourceRepo;
import la.owl.internal_reservation.core.domain.resource.models.Resource;
import la.owl.internal_reservation.core.domain.resource.models.RoomInfo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminRoomRegisterService {
  private final ResourceRepo resourceRepo;

  /**
   * 회의실 등록
   */
  @Transactional
  public UUID registerRoom(RoomRegisterInput input) {
    RoomInfo roomInfo = RoomInfo.create(
        input.getCapacity(),
        input.getAmenities()
    );

    Resource resource = Resource.createRoom(
        input.getTitle(),
        input.getDescription(),
        input.getLocation(),
        roomInfo
    );

    return resourceRepo.save(resource).getId();
  }
}