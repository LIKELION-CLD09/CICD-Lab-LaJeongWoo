package la.owl.internal_reservation.core.global.bootstrap;

import java.util.List;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import la.owl.internal_reservation.core.domain.member.MemberRepo;
import la.owl.internal_reservation.core.domain.member.models.Member;
import la.owl.internal_reservation.core.domain.resource.ResourceRepo;
import la.owl.internal_reservation.core.domain.resource.models.Resource;
import lombok.RequiredArgsConstructor;

/**
 * 서버 시작 시 초기 시드 데이터 준비.
 *
 * 직원: employee01@example.com ~ employee10@example.com / 비밀번호 asdasd123!!
 * 
 * 회의실: SEED-ROOM-01 ~ SEED-ROOM-20
 * 
 * 장비: SEED-EQP-001 ~ SEED-EQP-100
 */
@Component
@RequiredArgsConstructor
public class InitialSeedBootstrap implements ApplicationRunner {
  private static final String DEV_PASSWORD = "asdasd123!!";

  private final MemberRepo memberRepo;
  private final ResourceRepo resourceRepo;
  private final PasswordEncoder passwordEncoder;

  @Override
  @Transactional
  public void run(ApplicationArguments args) {
    seedEmployees();
    seedRooms();
    seedEquipments();
  }

  private void seedEmployees() {
    String encodedPassword = passwordEncoder.encode(DEV_PASSWORD);

    List<Member> newMembers = SeedDataFactory
        .employees(encodedPassword)
        .filter(member -> memberRepo
            .findByEmail(member.getEmail())
            .isEmpty())
        .toList();

    memberRepo.saveAll(newMembers);
  }

  private void seedRooms() {
    List<Resource> newRooms = SeedDataFactory
        .rooms()
        .filter(room -> !resourceRepo.existsByTitle(room.getTitle()))
        .toList();

    resourceRepo.saveAll(newRooms);
  }

  private void seedEquipments() {
    List<Resource> newEquipments = SeedDataFactory
        .equipments()
        .filter(equipment -> !resourceRepo.existsByTitle(equipment.getTitle()))
        .toList();

    resourceRepo.saveAll(newEquipments);
  }
}