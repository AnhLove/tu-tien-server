package vn.tutien.tutienserver.cultivation;

import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode
public class PlayerPathCultivationId implements Serializable {

    private Long playerId;
    private Byte pathId;

    public PlayerPathCultivationId(Long playerId, Byte pathId) {
        this.playerId = playerId;
        this.pathId = pathId;
    }
}