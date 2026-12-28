package la.owl.internal_reservation.core.global.bootstrap;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import la.owl.internal_reservation.core.domain.member.models.Member;
import la.owl.internal_reservation.core.domain.resource.models.EquipmentInfo;
import la.owl.internal_reservation.core.domain.resource.models.Resource;
import la.owl.internal_reservation.core.domain.resource.models.RoomInfo;

/**
 * 초기 시드용 엔티티 스펙 생성
 */
public class SeedDataFactory {
  private static final int EMPLOYEE_COUNT = 10;
  private static final int ROOM_COUNT = 20;
  private static final int EQUIPMENT_COUNT = 100;

  private static final String[] BUILDINGS = { "본관", "별관" };
  private static final String[] AMENITY_POOL = {
      "프로젝터",
      "화이트보드",
      "화상회의",
      "TV",
  };
  private static final String[] EQUIPMENT_CATEGORIES = {
      "노트북",
      "프로젝터",
      "마이크",
      "카메라",
      "스피커",
  };
  private static final String[] EQUIPMENT_MODELS = {
      "ThinkPad X1",
      "Epson EB-X49",
      "Shure SM58",
      "Logitech C920",
      "JBL Charge 5",
  };

  static Stream<Member> employees(String encodedPassword) {
    return IntStream
        .rangeClosed(1, EMPLOYEE_COUNT)
        .mapToObj(index -> createEmployee(index, encodedPassword));
  }

  static Stream<Resource> rooms() {
    return IntStream
        .rangeClosed(1, ROOM_COUNT)
        .mapToObj(SeedDataFactory::createRoom);
  }

  static Stream<Resource> equipments() {
    return IntStream
        .rangeClosed(1, EQUIPMENT_COUNT)
        .mapToObj(SeedDataFactory::createEquipment);
  }

  private static Member createEmployee(
      int index,
      String encodedPassword
  ) {
    String email = String.format("employee%02d@example.com", index);

    return Member.createMember(
        email,
        encodedPassword,
        "직원" + index
    );
  }

  private static Resource createRoom(int index) {
    int indexOffset = index - 1;
    int floorCount = 5;
    int floorMin = 1;
    long capacityMin = 4L;
    int capacityRange = 17;

    // 회의실 제목 생성
    String title = String.format("SEED-ROOM-%02d", index);

    // 회의실 위치 생성
    String building = BUILDINGS[indexOffset % BUILDINGS.length];

    // 회의실 층 생성
    int floor = (indexOffset % floorCount) + floorMin;

    // 회의실 위치 생성
    String location = String.format("%s %d층", building, floor);

    // 회의실 수용 인원 생성
    long capacity = capacityMin + (indexOffset % capacityRange);

    // 회의실 편의 시설 생성
    List<String> amenities = List.of(
        AMENITY_POOL[indexOffset % AMENITY_POOL.length],
        AMENITY_POOL[index % AMENITY_POOL.length]
    );

    // 회의실 설명 생성
    String description = String.format(
        "%s %s — 수용 인원 %d명",
        location,
        title,
        capacity
    );

    return Resource.createRoom(
        title,
        description,
        location,
        RoomInfo.create(capacity, amenities)
    );
  }

  private static Resource createEquipment(int index) {
    int indexOffset = index - 1;
    String storageLocation = "장비 보관실";
    String assetTagPrefix = "IT-SEED";

    // 장비 제목 생성
    String title = String.format("SEED-EQP-%03d", index);

    // 장비 분류 생성
    String category = EQUIPMENT_CATEGORIES[indexOffset % EQUIPMENT_CATEGORIES.length];

    // 장비 모델명 생성
    String modelName = EQUIPMENT_MODELS[indexOffset % EQUIPMENT_MODELS.length];

    // 장비 관리/시리얼 번호 생성
    String assetTag = String.format("%s-%03d", assetTagPrefix, index);

    // 장비 위치 생성
    String location = storageLocation;

    // 장비 설명 생성
    String description = String.format(
        "%s %s (%s)",
        category,
        modelName,
        assetTag
    );

    return Resource.createEquipment(
        title,
        description,
        location,
        EquipmentInfo.create(category, modelName, assetTag)
    );
  }
}