package se.iths.grupp1.grupparbetemongodb.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "desserts")
public class Dessert {
    @Id
    private String id;
    private String name;
    private String category;
    private Boolean glutenFree;

    public Dessert() {
    }

    public Dessert(String name) {
        this.name = name;
    }

    public Dessert(String name, String category, Boolean glutenFree) {
        this.name = name;
        this.category = category;
        this.glutenFree = glutenFree;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Boolean getGlutenFree() {
        return glutenFree;
    }

    public void setGlutenFree(Boolean glutenFree) {
        this.glutenFree = glutenFree;
    }

    @Override
    public String toString() {
        return "Dessert{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", glutenFree=" + glutenFree +
                '}';
    }
}