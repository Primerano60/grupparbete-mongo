package se.iths.grupp1.grupparbetemongodb.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document (collection = "food")

public class Food {

    @Id
    private String id;
    private String name;
    private String category;
    private Boolean vegetarian;

    public Food (String name, String category, Boolean vegetarian){

        this.name = name;
        this.category = category;
        this.vegetarian = vegetarian;

    }

    public String getId() {
        return id;

    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public Boolean getVegetarian() {
        return vegetarian;
    }

    @Override
    public String toString() {
        return "Food{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", vegetarian=" + vegetarian +
                '}';
    }
}
