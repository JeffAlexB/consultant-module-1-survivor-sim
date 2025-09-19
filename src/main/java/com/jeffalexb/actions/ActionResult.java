package com.jeffalexb.actions;

public record ActionResult(
        String actionName,
        double baseEffectiveness,
        double finalEffectiveness,
        String notes) {

    @Override
    public String toString() {
        return "[" + actionName + "] has a base score of: " + baseEffectiveness + ", with a final score of: " + finalEffectiveness + " -> " + notes;
    }
}
