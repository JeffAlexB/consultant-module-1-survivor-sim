package com.jeffalexb.actions;

import lombok.Getter;
import com.jeffalexb.classes.Survivor;
import com.jeffalexb.model.Action;
import com.jeffalexb.model.ActionWeights;
import com.jeffalexb.model.Skills;

import java.util.EnumSet;

@Getter
public class WeightedAction implements Action {
    private final String name;
    private final ActionWeights weights;
    private final EnumSet<Skills> relevantSkills;

    public WeightedAction(String name, ActionWeights weights, EnumSet<Skills> relevantSkills) {
        this.name = name;
        this.weights = weights;
        if (relevantSkills == null) {
            this.relevantSkills = EnumSet.noneOf(Skills.class);
        } else {
            this.relevantSkills = EnumSet.copyOf(relevantSkills);
        }
    }

    public ActionResult execute(Survivor survivor) {
        double bonusSkill = 0;
        EnumSet<Skills> skillCheck = survivor.getSkills();
        if (survivor.getSkills() != null && relevantSkills != null) {
            for (Skills skill : relevantSkills){
                if (skillCheck.contains(skill)){
                    bonusSkill += 1;
                }
            }
        }

        double initialEffectiveness = survivor.getAttributes().weightedAttributes(weights) * 10;
        double bonus = initialEffectiveness * (0.2 * bonusSkill);
        double finalEffectiveness = initialEffectiveness + bonus;

        String notes = "";
        if (bonusSkill > 0) {
            notes += "Skill bonus: " + bonusSkill;
        } else {
            notes += "No bonus";
        }

        return new ActionResult(name, initialEffectiveness, finalEffectiveness, notes);
    }
}
