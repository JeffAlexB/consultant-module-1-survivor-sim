package actions;

import org.junit.jupiter.api.Test;
import com.jeffalexb.exceptions.InvalidAttributeWeightsException;
import com.jeffalexb.items.Consumable;
import com.jeffalexb.actions.ActionType;
import com.jeffalexb.actions.GameAction;
import com.jeffalexb.classes.CareGiver;
import com.jeffalexb.classes.Survivor;
import com.jeffalexb.exceptions.InvalidActionException;
import com.jeffalexb.model.ActionWeights;
import com.jeffalexb.model.Item;
import com.jeffalexb.model.Skills;

import java.util.EnumSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestGameAction {
    @Test
    public void testConstructor_StoresDataFields() {
        // Arrange
        String name = "Smack";
        ActionType type = ActionType.Disable;
        String effect = "Smacked around";
        String target = "Target";
        ActionWeights weights = new ActionWeights(1,0,0,0,0,0,0);
        List<Item> requiredItems = List.of(new Consumable("Rubber duck", 1, 1));
        EnumSet<Skills> relevantSkills = EnumSet.noneOf(Skills.class);
        // Act-ish
        GameAction action = new GameAction(name, type, effect, target, weights, requiredItems, relevantSkills);
        // Assert
        assertEquals(name, action.getName());
        assertEquals(type, action.getType());
        assertEquals(effect, action.getEffect());
        assertEquals(target, action.getTarget());
        assertEquals(weights, action.getWeights());
        assertEquals(requiredItems, action.getRequiredItems());
        assertEquals(relevantSkills, action.getRelevantSkills());
    }

    @Test
    void testExecute_NotLoaded_ThrowsErrorWheMissing() {
        // Arrange
        Survivor emily = new CareGiver("Emily");
        // instanced, but not 'loaded'
        Item duck = new Consumable("Rubber duck", 1, 1);
        ActionWeights weight = new ActionWeights(1,0,0,0,0,0,0);
        GameAction testAction = new GameAction(
                "Smack", ActionType.Disable, "Smacked around again", "Target",
                weight, List.of(duck), EnumSet.noneOf(Skills.class)
        );
        // Act + Assert
        assertThrows(InvalidActionException.class, () -> emily.performAction(testAction));
    }

    @Test
    void testExecute_WithBadWeights_ThrowsInvalidAttributeWeights() {
        assertThrows(InvalidAttributeWeightsException.class,
                () -> new ActionWeights(0.7, 0, 0, 0, 0, 0, 0));
    }

    @Test
    void testExecute_WithValidWeights_ThrowsInvalidAttributeWeights() {
        // arrange
        Survivor emily = new CareGiver("Emily");
        Consumable rag = new Consumable("Rag", 0.1, 1);
        emily.load(rag);
        ActionWeights testWeights = new ActionWeights(1, 0, 0, 0, 0, 0, 0);
        // act
        GameAction testAction = new GameAction("Test", ActionType.Heal, "", null, testWeights, List.of(rag), EnumSet.noneOf(Skills.class));
        // assert
        assertNotNull(emily.performAction(testAction));
    }
}
