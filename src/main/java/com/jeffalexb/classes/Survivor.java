package com.jeffalexb.classes;

import lombok.Getter;
import lombok.Setter;
import com.jeffalexb.actions.ActionResult;
import com.jeffalexb.exceptions.InvalidLoadException;
import com.jeffalexb.model.Action;
import com.jeffalexb.model.Item;
import com.jeffalexb.model.Skills;
import com.jeffalexb.model.SurvivorAttributes;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

@Getter
@Setter
public abstract class Survivor {
    private String name;
    private SurvivorAttributes attributes;
    private List<Item> gear = new ArrayList<>();
    private EnumSet<Skills> skills;

    public Survivor(String name,
                    SurvivorAttributes attributes,
                    EnumSet<Skills> skills) {
        this.name = name;
        this.attributes = attributes;
        this.skills = skills;
    }

    public List<Item> getGear() {
        return List.copyOf(gear);
    }

    public double getMaxWeight() {
        return 10 + 3 * (int) attributes.getStrength();
    }

    public double getCurrentWeight() {
        double weight = 0;
        for (Item item : gear) {
            weight += item.getWeight();
        }
        return weight;
    }

    public boolean tryLoad(Item item) {
        double total = getCurrentWeight() + item.getWeight();
        if (total <= getMaxWeight()) {
            gear.add(item);
            return true;
        }
        return false;
    }

    public String load(Item item){
        if (!tryLoad(item)) {
            throw new InvalidLoadException(
                    "Load exceeds max: " + (getCurrentWeight() + item.getWeight())
                            + " > " + getMaxWeight()
            );
        }
        return "loaded " + item.getName() + "!";
    }

    public boolean unload(Item item){
        return gear.remove(item);
    }



    public ActionResult performAction(Action action){
        return action.execute(this);
    }

    public String display(){
        return """
                Survivor: %s
                Attributes: %s
                Skills: %s
                Gear: %s
                Carry weight: %d / %d
                """.formatted(name, attributes, skills, gear, getCurrentWeight(), getMaxWeight());
    }
}
