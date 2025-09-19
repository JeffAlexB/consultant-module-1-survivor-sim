package com.jeffalexb.classes;

import com.jeffalexb.model.Skills;
import com.jeffalexb.model.SurvivorAttributes;

import java.util.EnumSet;

public class Outlaw extends Survivor {
    private static final SurvivorAttributes defaults = SurvivorAttributes.outlawDefault();
    private static final EnumSet<Skills> defaultSkills = EnumSet.of(Skills.ImprovisedCombat,
            Skills.StealthCombat, Skills.Intimidation, Skills.TrapSetting);

    public Outlaw (String name) {
        super(name, defaults, defaultSkills);
    }
}
