package com.jeffalexb.items;

import lombok.Getter;
import com.jeffalexb.model.Item;

@Getter
public class Consumable extends Item {
    private int uses;

    public Consumable(String name, double weight, int uses) {
        super(name, weight);
        if (uses < 0) {
            throw new IllegalArgumentException("uses must be > 0");
        }
        this.uses = uses;
    }

    public void reduceUses(int number) {
        if (uses < 0) {
            throw new IllegalArgumentException("no uses left!");
        }
        uses--;
    }

    @Override
    public String toString(){
        return super.toString() + " [uses left: " + uses + "]";
    }
}
