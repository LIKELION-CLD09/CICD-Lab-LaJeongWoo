package la.owl.internal_reservation.core.domain.resource;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;
import la.owl.internal_reservation.core.domain.resource.models.Resource;

@Repository
public interface ResourceRepo extends JpaRepository<Resource, UUID> {
  boolean existsByTitle(String title);

  /**
   * 동일 자원에 대한 예약 생성 직렬화용 (일반 조회 SELECT와는 별개)
   */
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("select r from Resource r where r.id = :id")
  Optional<Resource> findByIdForUpdate(
      @Param("id")
      UUID id
  );
}