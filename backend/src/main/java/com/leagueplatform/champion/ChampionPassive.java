package champion;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class ChampionPassive {
    @AttributeOverride(name = "name", column = @Column(name = "passive_name"))
    private String name;

    @AttributeOverride(name = "description", column = @Column(name = "passive_description"))
    private String description;

    @AttributeOverride(name = "imageFull", column = @Column(name = "passive_image_Full"))
    private String imageFull;

}
