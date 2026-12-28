package la.owl.internal_reservation.core.domain.base;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.SQLRestriction;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.github.f4b6a3.uuid.UuidCreator;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@SQLRestriction("deleted_at IS NULL")
@NoArgsConstructor
@Getter
@Setter
public abstract class BaseEntity {
  @Id
  @Column(
      name = "id",
      nullable = false,
      updatable = false
  )
  private UUID id = UuidCreator.getTimeOrderedEpoch();

  @CreatedDate
  @Column(
      name = "created_at",
      nullable = false,
      updatable = false
  )
  private LocalDateTime createdAt = LocalDateTime.now();

  @LastModifiedDate
  @Column(
      name = "updated_at",
      nullable = false
  )
  private LocalDateTime updatedAt;

  @Column(
      name = "deleted_at",
      nullable = true
  )
  private LocalDateTime deletedAt;

  public void softDelete() {
    this.deletedAt = LocalDateTime.now();
  }
}