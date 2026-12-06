package champion;

public enum ChampionTag {

    FIGHTER("Fighter"), TANK("Tank"), MAGE("Mage"), ASSASSIN("Assassin"),

    MARKSMAN("Marksman"), SUPPORT("Support");

    private String value;

     ChampionTag(String value) {
        this.value = value;
    }


}
