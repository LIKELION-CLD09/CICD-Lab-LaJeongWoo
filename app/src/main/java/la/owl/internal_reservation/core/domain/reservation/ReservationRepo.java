package la.owl.internal_reservation.core.domain.reservation;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import la.owl.internal_reservation.core.domain.reservation.models.Reservation;

@Repository
public interface ReservationRepo extends JpaRepository<Reservation, UUID> {
}