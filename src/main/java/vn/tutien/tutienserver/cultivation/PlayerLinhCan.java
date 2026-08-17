package vn.tutien.tutienserver.cultivation;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "player_linh_can")
public class PlayerLinhCan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "player_id", nullable = false)
    private Long playerId;

    @Column(name = "path_id", nullable = false)
    private Byte pathId;

    @Enumerated(EnumType.STRING)
    @Column(name = "quality", nullable = false)
    private Quality quality = Quality.thuong;

    @Column(name = "element")
    private String element;

    @Column(name = "acquired_at", nullable = false, updatable = false)
    private LocalDateTime acquiredAt;

    public enum Quality {
        thuong, hiem, cuc_pham
    }
}