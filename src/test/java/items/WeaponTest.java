package items;

import org.junit.jupiter.api.Test;

import com.jeffalexb.items.Weapon;
import com.jeffalexb.model.DamageType;
import com.jeffalexb.model.Item;

import static org.junit.jupiter.api.Assertions.*;

public class WeaponTest {
    @Test
    public void testWeaponName_ReturnsEqual() {
        // arrange
        String testName = "Sword";
        // act
        Weapon weapon = new Weapon("Sword", 6, DamageType.SLASH);
        // assert
        assertEquals(testName, weapon.getName());
    }

    @Test
    public void testWeaponName_ReturnsNotEqual() {
        // arrange
        String testName = "Rubber Duck";
        // act
        Weapon weapon = new Weapon("Sword", 6, DamageType.SLASH);
        // assert
        assertNotEquals(testName, weapon.getName());
    }

    @Test
    public void testWeaponWeight_ReturnsEqual() {
        // arrange
        int testWeight = 6;
        // act
        Weapon weapon = new Weapon("Sword", 6, DamageType.SLASH);
        // assert
        assertEquals(testWeight, weapon.getWeight());
    }

    @Test
    public void testWeaponWeight_ReturnsNotEqual() {
        // arrange
        int testWeight = 100;
        // act
        Weapon weapon = new Weapon("Sword", 6, DamageType.SLASH);
        // assert
        assertNotEquals(testWeight, weapon.getWeight());
    }

    @Test
    public void testWeaponDamageType_ReturnsEqual(){
        DamageType testDamageType = DamageType.SLASH;
        Weapon weapon = new Weapon("Sword", 6, DamageType.SLASH);
        assertEquals(testDamageType, weapon.getDamageType());
    }

    @Test
    public void testWeaponDamageType_ReturnsNotEqual(){
        DamageType testDamageType = DamageType.OTHERS_MAYBE;
        Weapon weapon = new Weapon("Sword", 6, DamageType.SLASH);
        assertNotEquals(testDamageType, weapon.getDamageType());
    }

    @Test
    public void testWeaponType() {
        // arrange & act
        Weapon weapon = new Weapon("Sword", 6, DamageType.SLASH);
        // assert
        assertInstanceOf(Item.class, weapon);
        assertInstanceOf(Weapon.class, weapon);
    }
}
