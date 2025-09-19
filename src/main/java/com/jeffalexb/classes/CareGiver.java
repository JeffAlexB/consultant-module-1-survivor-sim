package com.jeffalexb.classes;

import com.jeffalexb.model.Skills;
import com.jeffalexb.model.SurvivorAttributes;

import java.util.EnumSet;

public class CareGiver extends Survivor {
    private static final SurvivorAttributes defaults = SurvivorAttributes.caregiverDefault();
    private static final EnumSet<Skills> defaultSkills = EnumSet.of(Skills.FieldMedicine,
            Skills.PsychologicalSupport, Skills.Cooking);

    public CareGiver(String name) {
        super(name, defaults, defaultSkills);
    }
}
