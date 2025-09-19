package com.jeffalexb.items;

import lombok.Getter;
import com.jeffalexb.model.DamageType;
import com.jeffalexb.model.Item;

@Getter
public class Weapon extends Item {
    private DamageType damageType;

    public Weapon(String name, double weight, DamageType damage) {
        super(name, weight);
        this.damageType = damage;
    }

    @Override
    public String toString() {
        return super.toString() + " [" + damageType + "]";
    }
}
