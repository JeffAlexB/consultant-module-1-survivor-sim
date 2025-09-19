package com.jeffalexb.actions;

import lombok.Getter;
import com.jeffalexb.classes.Survivor;
import com.jeffalexb.exceptions.InvalidActionException;
import com.jeffalexb.exceptions.InvalidAttributeWeightsException;
import com.jeffalexb.model.Action;
import com.jeffalexb.model.ActionWeights;
import com.jeffalexb.model.Item;
import com.jeffalexb.model.Skills;

import java.util.EnumSet;
import java.util.List;

@Getter
public class GameAction implements Action {
    private final String name;
    private final ActionType type;
    private final String effect;
    private final String target;
    private final ActionWeights weights;
    private final List<Item> requiredItems;
    private final EnumSet<Skills> relevantSkills;

    public GameAction(String name, ActionType type, String effect, String target, ActionWeights weights,
                      List<Item> requiredItems, EnumSet<Skills> relevantSkills) {
        this.name = name;
        this.type = type;
        this.effect = effect;
        this.target = target;
        this.weights = weights;
        this.requiredItems = List.copyOf(requiredItems);
        this.relevantSkills = EnumSet.copyOf(relevantSkills);
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public ActionResult execute(Survivor survivor) {
        double sum = weights.sum();
        if (sum != 1.0) {
            throw new InvalidAttributeWeightsException(
                    "Character stat weights need to total 1!"
            );
        }
        requiredItems(survivor);
        WeightedAction weightedAction = new WeightedAction(name, weights, relevantSkills);

        return survivor.performAction(weightedAction);
    }

    public void requiredItems(Survivor survivor){
        for (Item elements: requiredItems) {
            if (!survivor.getGear().contains(elements)) {
                throw new InvalidActionException("Gear is missing!");
            }
        }
    }

}
