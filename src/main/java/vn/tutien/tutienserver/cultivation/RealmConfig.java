package vn.tutien.tutienserver.cultivation;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(name = "realm_config")
public class RealmConfig {

    @Id
    private Byte level;

    @Column(name = "major_realm", nullable = false)
    private String majorRealm;

    @Column(name = "sub_stage", nullable = false)
    private String subStage;

    @Column(name = "tu_vi_required", nullable = false)
    private Long tuViRequired;

    @Column(name = "stat_multiplier", nullable = false)
    private BigDecimal statMultiplier;
}