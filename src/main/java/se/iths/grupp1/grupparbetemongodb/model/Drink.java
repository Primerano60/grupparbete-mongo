package se.iths.grupp1.grupparbetemongodb.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "drinks")
public class Drink {
    @Id
    private String id;
    private String name;
    private String type;
    private Double alcoholPercentage;
    private Integer volumeMl;

    public Drink() {
    }

    public Drink(String name, Double alcoholPercentage) {
        this.name = name;
        this.alcoholPercentage = alcoholPercentage;
    }

    public Drink(String name, String type, Double alcoholPercentage, Integer volumeMl) {
        this.name = name;
        this.type = type;
        this.alcoholPercentage = alcoholPercentage;
        this.volumeMl = volumeMl;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getAlcoholPercentage() {
        return alcoholPercentage;
    }

    public void setAlcoholPercentage(Double alcoholPercentage) {
        this.alcoholPercentage = alcoholPercentage;
    }

    public Integer getVolumeMl() {
        return volumeMl;
    }

    public void setVolumeMl(Integer volumeMl) {
        this.volumeMl = volumeMl;
    }

    @Override
    public String toString() {
        String displayType = (type != null && !type.isBlank()) ? type : "Unspecified type";
        String displayVolume = (volumeMl != null) ? volumeMl + " ml" : "unknown volume";
        return String.format("%s (%s) - %.1f%% ABV, %s",
                name, displayType, alcoholPercentage, displayVolume);
    }
}
