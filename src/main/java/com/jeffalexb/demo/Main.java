package com.jeffalexb.demo;

import com.jeffalexb.items.Consumable;
import com.jeffalexb.actions.GameAction;
import com.jeffalexb.actions.ActionType;
import com.jeffalexb.classes.CareGiver;
import com.jeffalexb.classes.Survivor;
import com.jeffalexb.model.ActionWeights;
import com.jeffalexb.model.Skills;
import com.jeffalexb.model.*;

import java.util.EnumSet;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // placeholder for weighted formula testing
        Survivor emily = new CareGiver("Emily");
        Consumable chloroform = new Consumable("Chloroform", 0.1, 1);
        emily.load(chloroform);
        Consumable rag = new Consumable("Rag", 0.1, 10);
        emily.load(rag);
        // weights like the example
        ActionWeights weights = new ActionWeights(
                0.1,0, 0.5, 0.2,
                0.2, 0, 0);

        GameAction firstAid = new GameAction(
                "Dodgy First Aid",
                ActionType.Heal,
                "Target is incapacitated for some time, depending on the drug used",
                "Steven",
                weights,
                List.of(chloroform, rag),
                EnumSet.of(Skills.FieldMedicine, Skills.Intimidation)
        );

        //ActionResult result = firstAid.execute(emily);
        System.out.println(emily.performAction(firstAid));
    }
}