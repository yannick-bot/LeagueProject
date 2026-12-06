package champion;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "champions")
@Data
 class Champion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String riotId;

    @Column(nullable = false, unique = true)
    private String riotKey;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String name;

    private String lore;

    private String imageFull;

    @Embedded
    private ChampionPassive passive;

    @Embedded
    private ChampionStats stats;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    private Set<ChampionTag> tags = new HashSet<>();

    @OneToMany(mappedBy = "champion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ChampionSpell> spells = new ArrayList<>();

    public void addSpell(ChampionSpell spell) {
        spell.setChampion(this);
        spells.add(spell);
    }
}
