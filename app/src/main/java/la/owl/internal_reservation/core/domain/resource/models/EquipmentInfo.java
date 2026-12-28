package la.owl.internal_reservation.core.domain.resource.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class EquipmentInfo {
  @Column(name = "equipment_category")
  private String category;

  @Column(name = "equipment_model_name")
  private String modelName;

  @Column(name = "equipment_asset_tag")
  private String assetTag;

  public static EquipmentInfo create(
      String category,
      String modelName,
      String assetTag
  ) {
    return new EquipmentInfo(category, modelName, assetTag);
  }
}