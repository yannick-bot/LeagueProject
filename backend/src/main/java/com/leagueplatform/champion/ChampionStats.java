package champion;

import jakarta.persistence.Embeddable;

@Embeddable
public class ChampionStats {
    private Double hp;

    private Double mp;

    private Double moveSpeed;

    private Double armor;

    private Double spellBlock;

    private Double attackDamage;

    private Double attackRange;

    private Double hpPerLevel;

    private Double mpPerLevel;

    private Double armorPerLevel;

    private Double spellBlockPerLevel;

    private Double hpRegen;

    private Double hpRegenPerLevel;

    private Double mpRegen;

    private Double mpRegenPerLevel;

    private Double crit;

    private Double critPerLevel;

    private Double attackDamagePerLevel;

    private Double attackSpeedPerLevel;

    private Double attackSpeed;
}
