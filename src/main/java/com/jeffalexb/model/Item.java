package com.jeffalexb.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Item {
    private String name;
    private double weight;

    public Item(String name, double weight) {
        if (weight < 0){
            throw new IllegalArgumentException("Weight needs to be > 0");
        }
        this.name = name;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return name + " (" + weight + ")";
    }
}
