package com.jeffalexb.model;

import lombok.Getter;
import com.jeffalexb.exceptions.InvalidAttributeWeightsException;

@Getter
public final class ActionWeights extends SurvivorAttributes {

    public ActionWeights(double strength, double agility, double trustworthiness, double intelligence,
                         double courage, double endurance, double leadership) {
        super(strength, agility, trustworthiness, intelligence, courage, endurance, leadership);

        // disallow negatives
        if (strength < 0 || endurance < 0 || agility < 0 || courage < 0
                || intelligence < 0 || leadership < 0 || trustworthiness < 0) {
            throw new InvalidAttributeWeightsException("Attributes cannot be negative");
        }
        // must be ~1.0 (reject < 1 and > 1 beyond tolerance)
        double sum = strength + endurance + agility + courage + intelligence + leadership + trustworthiness;
        if (sum != 1) {
            throw new InvalidAttributeWeightsException("Sum of weights must be 1.0!");
        }
    }

    public double sum(){
        return getStrength()+getEndurance()+getAgility()+getCourage()
        +getIntelligence()+getLeadership()+getTrustworthiness();
    }

    @Override
    public String toString() {
        return "Str: " + getStrength() + ", End: " + getEndurance() + ", Agi: " + getAgility()
                + ", Cge: " + getCourage() + ", Int: " + getIntelligence() + ", Ldr: " + getLeadership()
                + ", Tru: " + getTrustworthiness();
    }
}
