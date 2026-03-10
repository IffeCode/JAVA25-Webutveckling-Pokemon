package org.example.pokemonweb.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "pokemon")
public class PokemonInfo {
    @Id
    private String id;
    private String name;
    private String type;
    private int HP;
    private int height;
    private int weight;

    public PokemonInfo() {}

    public PokemonInfo(String id, String name, String type, int HP, int height, int weight) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.HP = HP;
        this.height = height;
        this.weight = weight;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public int getHP() {
        return HP;
    }

    public void setHP(int HP) {
        this.HP = HP;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "PokemonInfo{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", HP=" + HP +
                ", height=" + height +
                ", weight=" + weight +
                '}';
    }
}
