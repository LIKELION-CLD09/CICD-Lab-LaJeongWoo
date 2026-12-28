package la.owl.internal_reservation.core.domain.resource.models;

import org.jspecify.annotations.Nullable;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import la.owl.internal_reservation.core.domain.base.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "resource")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Resource extends BaseEntity {
  @Enumerated(EnumType.STRING)
  @Column(
      name = "type",
      nullable = false
  )
  private ResourceType type;

  @Column(
      name = "title",
      nullable = false
  )
  private String title;

  @Column(
      name = "description",
      columnDefinition = "TEXT"
  )
  private String description;

  @Column(
      name = "location",
      nullable = false
  )
  private String location;

  @Enumerated(EnumType.STRING)
  @Column(
      name = "status",
      nullable = false
  )
  private ResourceStatus status;

  @Embedded
  @Nullable
  private RoomInfo roomInfo;

  @Embedded
  @Nullable
  private EquipmentInfo equipmentInfo;

  /**
   * 회의실 자원 생성
   */
  public static Resource createRoom(
      String title,
      String description,
      String location,
      RoomInfo roomInfo
  ) {
    Resource resource = new Resource();
    resource.setType(ResourceType.ROOM);
    resource.setTitle(title);
    resource.setDescription(description);
    resource.setLocation(location);
    resource.setStatus(ResourceStatus.AVAILABLE);
    resource.setRoomInfo(roomInfo);
    resource.setEquipmentInfo(null);

    return resource;
  }

  /**
   * 공용 장비 자원 생성
   */
  public static Resource createEquipment(
      String title,
      String description,
      String location,
      EquipmentInfo equipmentInfo
  ) {
    Resource resource = new Resource();
    resource.setType(ResourceType.EQUIPMENT);
    resource.setTitle(title);
    resource.setDescription(description);
    resource.setLocation(location);
    resource.setStatus(ResourceStatus.AVAILABLE);
    resource.setRoomInfo(null);
    resource.setEquipmentInfo(equipmentInfo);

    return resource;
  }

  /**
   * 회의실 여부 확인
   */
  public boolean isRoom() {
    return this.type == ResourceType.ROOM;
  }

  /**
   * 공용 장비 여부 확인
   */
  public boolean isEquipment() {
    return this.type == ResourceType.EQUIPMENT;
  }

  /**
   * 회의실 자원 수정
   */
  public void updateRoom(
      String title,
      String description,
      String location,
      ResourceStatus status,
      RoomInfo roomInfo
  ) {
    this.setTitle(title);
    this.setDescription(description);
    this.setLocation(location);
    this.setStatus(status);
    this.setRoomInfo(roomInfo);
    this.setEquipmentInfo(null);
  }

  /**
   * 공용 장비 자원 수정
   */
  public void updateEquipment(
      String title,
      String description,
      String location,
      ResourceStatus status,
      EquipmentInfo equipmentInfo
  ) {
    this.setTitle(title);
    this.setDescription(description);
    this.setLocation(location);
    this.setStatus(status);
    this.setRoomInfo(null);
    this.setEquipmentInfo(equipmentInfo);
  }
}