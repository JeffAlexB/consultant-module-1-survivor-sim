package classes;

import org.junit.jupiter.api.Test;

import com.jeffalexb.actions.ActionType;
import com.jeffalexb.actions.GameAction;
import com.jeffalexb.exceptions.InvalidActionException;
import com.jeffalexb.items.Consumable;
import com.jeffalexb.items.Tool;
import com.jeffalexb.items.Weapon;
import com.jeffalexb.classes.Outlaw;
import com.jeffalexb.classes.Survivor;
import com.jeffalexb.model.ActionWeights;
import com.jeffalexb.model.DamageType;
import com.jeffalexb.model.Skills;

import java.util.EnumSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class OutlawTest {
    @Test
    public void testOutlawConstructor_ReturnsEqual() {
        // arrange
        String testName = "Dixie";
        // act
        Survivor dixie = new Outlaw("Dixie");
        // assert
        assertEquals(testName, dixie.getName());
    }
    @Test
    public void testOutlawConstructor_ReturnsNotEqual() {
        // arrange
        String testName = "Bob";
        // act
        Survivor dixie = new Outlaw("Dixie");
        // assert
        assertNotEquals(testName, dixie.getName());
    }

    @Test
    public void testOutlawIsASurvivor_ReturnsInstanceOf(){
        // arrange & act
        Survivor dixie = new Outlaw("Dixie");
        // assert
        assertInstanceOf(Outlaw.class, dixie);
        assertInstanceOf(Survivor.class, dixie);
    }

    @Test
    public void testOutlawHasSkills() {
        // arrange
        EnumSet<Skills> expected = EnumSet.of(Skills.StealthCombat, Skills.Intimidation,
                Skills.ImprovisedCombat, Skills.TrapSetting);
        //act
        Survivor dixie = new Outlaw("Dixie");
        // assert
        assertEquals(expected, dixie.getSkills());
    }


    @Test
    public void testOutlawLoadGear_ReturnsTrue(){
        // arrange
        Weapon knife = new Weapon("Knife", 1, DamageType.SLASH);
        // act
        Survivor dixie = new Outlaw("Dixie");
        boolean loaded = dixie.tryLoad(knife);
        // assert
        assertTrue(loaded);
    }

    @Test
    public void testOutlawLoadGear_ReturnsFalse(){
        // arrange
        Tool giantAnvil = new Tool("Giant Anvil", 999, 999);
        // act
        Survivor dixie = new Outlaw("Dixie");
        boolean loaded = dixie.tryLoad(giantAnvil);
        // assert
        assertFalse(loaded);
    }

    @Test
    public void testOutlawUnloadGear_ReturnsTrue(){
        // arrange
        Weapon knife = new Weapon("Knife", 1, DamageType.SLASH);
        // act
        Survivor dixie = new Outlaw("Dixie");
        dixie.load(knife);
        // assert
        assertTrue(dixie.unload(knife));
    }

    @Test
    public void testOutlawUnloadGear_ReturnsFalse(){
        // arrange
        Weapon knife = new Weapon("Knife", 1, DamageType.SLASH);
        // act
        Survivor dixie = new Outlaw("Dixie");
        // assert
        assertFalse(dixie.unload(knife));
    }

    @Test
    public void testPerformAction_missingRequired_ReturnsThrowActionException() {
        // arrange
        Survivor dixie = new Outlaw("Dixie");
        Consumable caltrop = new Consumable("Caltrops", 1, 20);
        ActionWeights testWeights= new ActionWeights(1,0,0,0,0,0,0);
        // act
        GameAction testAction = new GameAction("Place trap", ActionType.Defend, "", null, testWeights, List.of(caltrop), EnumSet.of(Skills.TrapSetting));
        // assert
        assertThrows(InvalidActionException.class, () -> dixie.performAction(testAction));
    }
}
