package com.jeffalexb.classes;

import com.jeffalexb.model.Skills;
import com.jeffalexb.model.SurvivorAttributes;

import java.util.EnumSet;

public class Hero extends Survivor {
    private static final SurvivorAttributes defaults = SurvivorAttributes.heroDefault();
    private static final EnumSet<Skills> defaultSkills = EnumSet.of(Skills.Marksman,
            Skills.HeavyWeapons, Skills.BluntWeapons);

    public Hero(String name) {
        super(name, defaults, defaultSkills);
    }
}
