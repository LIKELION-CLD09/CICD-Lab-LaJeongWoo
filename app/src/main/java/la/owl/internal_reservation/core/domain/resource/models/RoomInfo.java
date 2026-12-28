package la.owl.internal_reservation.core.domain.resource.models;

import java.util.List;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class RoomInfo {
  @Column(name = "room_capacity")
  private Long capacity;

  @JdbcTypeCode(SqlTypes.JSON)
  @Column(
      name = "room_amenities",
      columnDefinition = "jsonb"
  )
  private List<String> amenities;

  public static RoomInfo create(
      Long capacity,
      List<String> amenities
  ) {
    return new RoomInfo(capacity, amenities);
  }
}