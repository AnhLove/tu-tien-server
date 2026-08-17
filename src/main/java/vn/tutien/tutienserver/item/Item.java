package vn.tutien.tutienserver.item;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "item")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private Type type;

    @Enumerated(EnumType.STRING)
    @Column(name = "rarity", nullable = false)
    private Rarity rarity;

    @Column(name = "path_id")
    private Byte pathId;

    @Column(name = "realm_level")
    private Byte realmLevel;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    public enum Type {
        pill, equipment, herb, enhance_material, refine_material, talisman, gem, misc
    }

    public enum Rarity {
        pho_thong, hiem, su_thi
    }
}