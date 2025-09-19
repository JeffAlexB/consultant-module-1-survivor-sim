package items;

import org.junit.jupiter.api.Test;

import com.jeffalexb.items.Consumable;
import com.jeffalexb.model.Item;

import static org.junit.jupiter.api.Assertions.*;

public class ConsumableTest {
    @Test
    public void testConsumableName_ReturnsEqual() {
        // arrange
        String testName = "Bandage";
        // act
        Consumable consumable = new Consumable("Bandage", 1, 1);
        // assert
        assertEquals(testName, consumable.getName());
    }

    @Test
    public void testConsumableName_ReturnsNotEqual() {
        // arrange
        String testName = "Plyers";
        // act
        Consumable consumable = new Consumable("Bandage", 1, 1);
        // assert
        assertNotEquals(testName, consumable.getName());
    }

    @Test
    public void testConsumableWeight_ReturnsEqual() {
        // arrange
        int testWeight = 1;
        // act
        Consumable consumable = new Consumable("Bandage", 1, 1);
        // assert
        assertEquals(testWeight, consumable.getWeight());
    }

    @Test
    public void testConsumableWeight_ReturnsNotEqual() {
        // arrange
        int testWeight = 100;
        // act
        Consumable consumable = new Consumable("Bandage", 1, 1);
        // assert
        assertNotEquals(testWeight, consumable.getWeight());
    }

    @Test
    public void testConsumableUses_ReturnsEqual() {
        // arrange
        int testUses = 1;
        // act
        Consumable consumable = new Consumable("Bandage", 1, 1);
        //assert
        assertEquals(testUses, consumable.getUses());
    }

    @Test
    public void testConsumableUses_ReturnsNotEqual() {
        // arrange
        int testUses = 1000;
        // act
        Consumable consumable = new Consumable("Bandage", 1, 1);
        //assert
        assertNotEquals(testUses, consumable.getUses());
    }

    @Test
    public void testConsumableType() {
        // arrange & act
        Consumable consumable = new Consumable("Bandage", 1, 1);
        // assert
        assertInstanceOf(Item.class, consumable);
        assertInstanceOf(Consumable.class, consumable);
    }
}