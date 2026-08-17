package vn.tutien.tutienserver.cultivation;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "player_path_cultivation")
public class PlayerPathCultivation {

    @EmbeddedId
    private PlayerPathCultivationId id;

    @Column(name = "current_level", nullable = false)
    private Byte currentLevel = 1;

    @Column(name = "current_tu_vi", nullable = false)
    private Long currentTuVi = 0L;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = false;

    @Column(name = "last_cultivate_at")
    private LocalDateTime lastCultivateAt;
}