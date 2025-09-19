package com.jeffalexb.model;

import lombok.Getter;
import com.jeffalexb.exceptions.InvalidAttributeWeightsException;

@Getter
public class SurvivorAttributes {
    private final double strength;
    private final double agility;
    private final double trustworthiness;
    private final double intelligence;
    private final double courage;
    private final double endurance;
    private final double leadership;

    public SurvivorAttributes(double strength, double agility, double trustworthiness, double intelligence,
                              double courage, double endurance, double leadership) {
        if (strength < 0 || endurance < 0 || agility < 0 || courage < 0
                || intelligence < 0 || leadership < 0 || trustworthiness < 0) {
            throw new InvalidAttributeWeightsException("Attributes cannot be negative");
        }
        this.strength = strength;
        this.agility = agility;
        this.trustworthiness = trustworthiness;
        this.intelligence = intelligence;
        this.courage = courage;
        this.endurance = endurance;
        this.leadership = leadership;
    }

    // default role attributes
    public static SurvivorAttributes caregiverDefault() {
        return new SurvivorAttributes(2.0,3.,8.0,8.0,
        5.0,6.0, 5.0);
    }
    public static SurvivorAttributes heroDefault() {
        return new SurvivorAttributes(9.0, 5.0, 2.0, 3.0,
                8.0, 6.0, 6.0);
    }
    public static SurvivorAttributes outlawDefault() {
        return new SurvivorAttributes(7.0,9.0,1.0,5.0,
                6.0,6.0,3.0);
    }

    public double weightedAttributes(SurvivorAttributes weights) {
        return strength       * weights.strength
                + endurance      * weights.endurance
                + agility        * weights.agility
                + courage        * weights.courage
                + intelligence   * weights.intelligence
                + leadership     * weights.leadership
                + trustworthiness* weights.trustworthiness;
    }

    @Override
    public String toString() {
        return "Str: " + getStrength() + ", End: " + getEndurance() + ", Agi: " + getAgility()
                + ", Cge: " + getCourage() + ", Int: " + getIntelligence() + ", Ldr: " + getLeadership()
                + ", Tru: " + getTrustworthiness();
    }

    // just in case 'legacy' breaks with new changes
    public int getStrengthInt(){
        return (int) Math.round(strength);
    }

    public int getEnduranceInt(){
        return (int) Math.round(endurance);
    }

    public int getAgilityInt(){
        return (int) Math.round(agility);
    }

    public int getCourageInt(){
        return (int) Math.round(courage);
    }

    public int getIntelligenceInt(){
        return (int) Math.round(intelligence);
    }

    public int getLeadershipInt(){
        return (int) Math.round(leadership);
    }

    public int getTrustworthinessInt(){
        return (int) Math.round(trustworthiness);
    }
}
