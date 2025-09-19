package gameplay;

import org.junit.jupiter.api.Test;
import com.jeffalexb.items.Consumable;
import com.jeffalexb.actions.ActionType;
import com.jeffalexb.actions.GameAction;
import com.jeffalexb.classes.CareGiver;
import com.jeffalexb.classes.Survivor;
import com.jeffalexb.exceptions.InvalidActionException;
import com.jeffalexb.model.ActionWeights;
import com.jeffalexb.model.Skills;

import java.util.EnumSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class testGameplay {
    @Test
    public void testAction_DodgyFirstAid_initial68_final816() {
        // Arrange
        Survivor emily = new CareGiver("Emily");
        Consumable chloroform = new Consumable("Chloroform", 0.1, 1);
        emily.load(chloroform);
        Consumable rag = new Consumable("Rag", 0.1, 1);
        emily.load(rag);
        // default: 2,6,3,5,8,5,8
        // weighted: 2*0.1 + 6*0 + 3*0.5 + 5*0.2 + 8*0.2 + 5*0 + 8*0 = 4.3 * 10
        ActionWeights testWeights = new ActionWeights(
                0.1, 0.0, 0.5, 0.2,
                0.2, 0.0, 0.0);
        // Act
        GameAction firstAid = new GameAction(
                "Dodgy First Aid",
                ActionType.Heal,
                "Target is incapacitated due to the inexperience healer.",
                "Steven",
                testWeights,
                List.of(chloroform,rag),
                EnumSet.of(Skills.FieldMedicine, Skills.Intimidation));
        // Assert
        assertEquals(68, emily.performAction(firstAid).baseEffectiveness());
        assertEquals(81.6, emily.performAction(firstAid).finalEffectiveness());
    }

    @Test
    public void testAction_MissingItem_ThroesError() {
        // Arrange
        Survivor emily = new CareGiver("Emily");
        Consumable chloroform = new Consumable("Chloroform", 0.1, 1);
        emily.load(chloroform);
        Consumable rag = new Consumable("Rag", 0.1, 1);
        // default: 2,6,3,5,8,5,8
        // weighted: 2*0.1 + 6*0 + 3*0.5 + 5*0.2 + 8*0.2 + 5*0 + 8*0 = 4.3 * 10
        ActionWeights testWeights = new ActionWeights(
                0.1, 0.0, 0.5, 0.2,
                0.2, 0.0, 0.0);
        // Act
        GameAction firstAid = new GameAction(
                "Dodgy First Aid",
                ActionType.Heal,
                "No target is incapacitated due to the inexperience healer.",
                null,
                testWeights,
                List.of(rag),
                EnumSet.noneOf(Skills.class));
        // Assert
        assertThrows(InvalidActionException.class, () -> emily.performAction(firstAid));
    }
}