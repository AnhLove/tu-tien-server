package vn.tutien.tutienserver.player;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "player")
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "character_name", nullable = false)
    private String characterName;

    @Column(name = "sect_id")
    private Long sectId;

    @Column(name = "reputation", nullable = false)
    private Integer reputation = 0;

    @Column(name = "currency_low", nullable = false)
    private Long currencyLow = 0L;

    @Column(name = "currency_mid", nullable = false)
    private Long currencyMid = 0L;

    @Column(name = "currency_high", nullable = false)
    private Long currencyHigh = 0L;

    @Column(name = "lifespan_years")
    private Integer lifespanYears;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}