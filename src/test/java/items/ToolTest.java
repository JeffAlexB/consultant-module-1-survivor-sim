package items;

import org.junit.jupiter.api.Test;

import com.jeffalexb.items.Tool;
import com.jeffalexb.model.Item;

import static org.junit.jupiter.api.Assertions.*;

public class ToolTest {
    @Test
    public void testToolName_ReturnsEqual() {
        // arrange
        String testName = "Hammer";
        // act
        Tool tool = new Tool("Hammer", 3, 10);
        // assert
        assertEquals(testName, tool.getName());
    }

    @Test
    public void testToolName_ReturnsNotEqual() {
        // arrange
        String testName = "Underwear";
        // act
        Tool tool = new Tool("Hammer", 3, 10);
        // assert
        assertNotEquals(testName, tool.getName());
    }

    @Test
    public void testToolWeight_ReturnsEqual() {
        // arrange
        int testWeight = 3;
        // act
        Tool tool = new Tool("Hammer", 3, 10);
        // assert
        assertEquals(testWeight, tool.getWeight());
    }

    @Test
    public void testToolWeight_ReturnsNotEqual() {
        // arrange
        int testWeight = 100;
        // act
        Tool tool = new Tool("Hammer", 3, 10);
        // assert
        assertNotEquals(testWeight, tool.getWeight());
    }

    @Test
    public void testToolUses_ReturnsEqual() {
        // arrange
        int testUses = 10;
        // act
        Tool tool = new Tool("Hammer", 3, 10);
        //assert
        assertEquals(testUses, tool.getDurability());
    }

    @Test
    public void testToolUses_ReturnsNotEqual() {
        // arrange
        int testUses = 1000;
        // act
        Tool tool = new Tool("Hammer", 3, 10);
        //assert
        assertNotEquals(testUses, tool.getDurability());
    }

    @Test
    public void testToolType() {
        // arrange & act
        Tool tool = new Tool("Hammer", 3, 10);
        // assert
        assertInstanceOf(Item.class, tool);
        assertInstanceOf(Tool.class, tool);
    }
}