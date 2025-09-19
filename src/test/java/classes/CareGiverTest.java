package classes;

import org.junit.jupiter.api.Test;

import com.jeffalexb.actions.ActionType;
import com.jeffalexb.actions.GameAction;
import com.jeffalexb.exceptions.InvalidActionException;
import com.jeffalexb.items.Consumable;
import com.jeffalexb.items.Tool;
import com.jeffalexb.classes.CareGiver;
import com.jeffalexb.classes.Survivor;
import com.jeffalexb.model.ActionWeights;
import com.jeffalexb.model.Skills;

import java.util.EnumSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CareGiverTest {
    @Test
    public void testCaregiverConstructor_ReturnsEqual(){
        // arrange
        String testName = "Emily";
        // act
        Survivor emily = new CareGiver("Emily");
        // assert
        assertEquals(testName, emily.getName());
    }

    @Test
    public void testCaregiverConstructor_ReturnsNotEqual(){
        // arrange
        String testName = "Steve";
        // act
        Survivor emily = new CareGiver("Emily");
        // assert
        assertNotEquals(testName, emily.getName());
    }

    @Test
    public void testCaregiverIsASurvivor_ReturnsInstanceOf(){
        // arrange & act
        Survivor emily = new CareGiver("Emily");
        // assert
        assertInstanceOf(CareGiver.class, emily);
        assertInstanceOf(Survivor.class, emily);
    }

    @Test
    public void testCaregiverHasSkills_ReturnsEqual() {
        // arrange
        EnumSet<Skills> expectedSkills = EnumSet.of(Skills.FieldMedicine, Skills.PsychologicalSupport, Skills.Cooking);
        // act
        Survivor emily = new CareGiver("Emily");
        // assert
        assertEquals(expectedSkills, emily.getSkills());
    }

    @Test
    public void testCaregiverLoadGear_ReturnsTrue(){
        // arrange
        Consumable medkit = new Consumable("Medkit", 3, 5);
        // act
        Survivor emily = new CareGiver("Emily");
        boolean loaded = emily.tryLoad(medkit);
        // assert
        assertTrue(loaded);
    }

    @Test
    public void testCaregiverLoadGear_ReturnsFalse(){
        // arrange
        Tool giantAnvil = new Tool("Giant Anvil", 999, 999);
        // act
        Survivor emily = new CareGiver("Emily");
        boolean loaded = emily.tryLoad(giantAnvil);
        // assert
        assertFalse(loaded);
    }

    @Test
    public void testCaregiverUnloadGear_ReturnsTrue(){
        // arrange
        Tool rope = new Tool("Rope", 1, 10);
        // act
        Survivor emily = new CareGiver("Emily");
        emily.load(rope);
        // assert
        assertTrue(emily.unload(rope));
    }

    @Test
    public void testCaregiverUnloadGear_ReturnsFalse(){
        // arrange
        Tool rope = new Tool("Rope", 1, 10);
        // act
        Survivor emily = new CareGiver("Emily");
        // assert
        assertFalse(emily.unload(rope));
    }

    @Test
    public void testPerformAction_missingRequired_ReturnsThrowActionException() {
        // arrange
        Survivor emily = new CareGiver("Emily");
        Consumable bandage = new Consumable("Bandage", 0.5, 1);
        ActionWeights testWeights= new ActionWeights(1,0,0,0,0,0,0);
        // act
        GameAction testAction = new GameAction("First Aid", ActionType.Heal, "", null, testWeights, List.of(bandage), EnumSet.of(Skills.FieldMedicine));
        // assert
        assertThrows(InvalidActionException.class, () -> emily.performAction(testAction));
    }
}
