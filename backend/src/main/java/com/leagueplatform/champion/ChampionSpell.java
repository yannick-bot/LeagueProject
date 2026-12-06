package champion;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Champion_spells")
@Data
 class ChampionSpell {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String spellId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String slot;

    private String description;

    private String cooldownBurn;

    private String costBurn;

    private String imageFull;

    @ManyToOne
    @JoinColumn(name = "champion_id", nullable = false)
    private Champion champion;
}
