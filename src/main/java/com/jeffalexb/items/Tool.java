package com.jeffalexb.items;

import lombok.Getter;
import com.jeffalexb.model.Item;

@Getter
public class Tool extends Item {
    private int durability;

    public Tool(String name, double weight, int durability) {
        super(name, weight);
        if(durability < 0) {
            throw new IllegalArgumentException("durability must be > 0");
        }
        this.durability = durability;
    }

    public void reduceDurability(int uses) {
        if (durability < 0) {
            throw new IllegalArgumentException("no durability left!");
        }
        durability--;
    }

    @Override
    public String toString(){
        return super.toString() + " [durability: " + durability + "]";
    }
}
