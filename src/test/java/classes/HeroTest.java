package classes;

import org.junit.jupiter.api.Test;
import com.jeffalexb.actions.ActionType;
import com.jeffalexb.actions.GameAction;
import com.jeffalexb.exceptions.InvalidActionException;
import com.jeffalexb.exceptions.InvalidLoadException;
import com.jeffalexb.items.Consumable;
import com.jeffalexb.items.Tool;
import com.jeffalexb.items.Weapon;
import com.jeffalexb.classes.Hero;
import com.jeffalexb.classes.Survivor;
import com.jeffalexb.model.ActionWeights;
import com.jeffalexb.model.DamageType;
import com.jeffalexb.model.Skills;

import java.util.EnumSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class HeroTest {
    @Test
    public void testHeroConstructor_ReturnsEqual(){
        // arrange
        String testName = "Harold";
        // act
        Survivor harold = new Hero("Harold");
        //assert
        assertEquals(testName, harold.getName());
    }

    @Test
    public void testHeroConstructor_ReturnsNotEqual(){
        // arrange
        String testName = "Sonja";
        // act
        Survivor harold = new Hero("Harold");
        //assert
        assertNotEquals(testName, harold.getName());
    }

    @Test
    public void testHeroIsASurvivor_ReturnsInstanceOf(){
        // arrange & act
        Survivor harold = new Hero("Harold");
        //assert
        assertInstanceOf(Hero.class, harold);
        assertInstanceOf(Survivor.class, harold);
    }

    @Test
    public void testHeroHasSkills_ReturnsEqual() {
        // arrange
        Survivor harold = new Hero("Harold");
        // act
        EnumSet<Skills> expected = EnumSet.of(Skills.Marksman, Skills.HeavyWeapons, Skills.BluntWeapons);
        // assert
        assertEquals(expected, harold.getSkills());
    }

    @Test
    public void testHeroLoadGear_ReturnsTrue(){
        // arrange
        Weapon sword = new Weapon("Sword", 6, DamageType.SLASH);
        // act
        Survivor harold = new Hero("Harold");
        boolean loaded = harold.tryLoad(sword);
        // assert
        assertTrue(loaded);
    }

    @Test
    public void testHeroLoadGear_ReturnsFalse(){
        // arrange
        Tool giantAnvil = new Tool("Giant Anvil", 999, 999);
        // act
        Survivor harold = new Hero("Harold");
        boolean loaded = harold.tryLoad(giantAnvil);
        // assert
        assertFalse(loaded);
        assertThrows(InvalidLoadException.class, () -> harold.load(giantAnvil));
    }

    @Test
    public void testHeroUnloadGear_ReturnsTrue(){
        // arrange
        Weapon sword = new Weapon("Sword", 6, DamageType.SLASH);
        // act
        Survivor harold = new Hero("Harold");
        harold.load(sword);
        // assert
        assertTrue(harold.unload(sword));
    }

    @Test
    public void testHeroUnloadGear_ReturnsFalse(){
        // arrange
        Weapon sword = new Weapon("Sword", 6, DamageType.SLASH);
        // act
        Survivor harold = new Hero("Harold");
        // assert
        assertFalse(harold.unload(sword));
    }

    @Test
    public void testPerformAction_missingRequired_ReturnsThrowActionException() {
        // arrange
        Survivor harold = new Hero("Harold");
        Consumable ammo = new Consumable("9mm Ammo", 0.2, 100);
        ActionWeights testWeights = new ActionWeights(1,0,0,0,0,0,0);
        // act
        GameAction testAction = new GameAction("Shoot", ActionType.Attack, "", null, testWeights, List.of(ammo), EnumSet.of(Skills.Marksman));
        // assert
        assertThrows(InvalidActionException.class, () -> harold.performAction(testAction));
    }
}
