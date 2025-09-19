package actions;

import org.junit.jupiter.api.Test;
import com.jeffalexb.actions.WeightedAction;
import com.jeffalexb.model.ActionWeights;
import com.jeffalexb.classes.CareGiver;
import com.jeffalexb.classes.Hero;
import com.jeffalexb.classes.Survivor;
import com.jeffalexb.model.Skills;

import java.util.EnumSet;

import static org.junit.jupiter.api.Assertions.*;

public class TestWeightedAction {
    @Test
    public void testExecuteNoSynergy_ReturnsBase(){
        // arrange
        Survivor bob = new Hero("Bob");
        // str 9*1*10 = 90 base
        ActionWeights testHeroWeights = new ActionWeights(1,0,0,0,
                0,0,0);
        // act
        WeightedAction testAction = new WeightedAction("Test", testHeroWeights, EnumSet.noneOf(Skills.class));
        // assert
        assertEquals(90.0, bob.performAction(testAction).baseEffectiveness());
        assertEquals(90.0, bob.performAction(testAction).finalEffectiveness());
    }

    @Test
    public void testExecuteOneSynergy_AddsBonus(){
        // arrange
        Survivor shelly = new CareGiver("Shelly");
        // str 2*0.5 + int 8*0.5 = 5 * 10 = 50 base
        ActionWeights testCareGiverWeights = new ActionWeights(0.5,0,0,0.5,
                0,0,0);
        // 50 base * (0.2 bonus * 1 skill) = 10 bonus + 50 base = 60 final points
        // act
        WeightedAction testAction = new WeightedAction("Test", testCareGiverWeights, EnumSet.of(Skills.PsychologicalSupport));
        // assert
        assertEquals(50.0, shelly.performAction(testAction).baseEffectiveness());
        assertEquals(60.0, shelly.performAction(testAction).finalEffectiveness());
    }

    @Test
    public void testExecuteNoSkills_ReturnsBase(){
        // arrange
        Survivor bob = new Hero("Bob");
        // str 9*1*10 = 90 base
        ActionWeights testHeroWeights = new ActionWeights(1,0,0,0,
                0,0,0);
        // act
        WeightedAction testAction = new WeightedAction("Test", testHeroWeights, null);
        // assert
        assertTrue(testAction.getRelevantSkills().isEmpty());
        assertEquals(90.0, bob.performAction(testAction).baseEffectiveness());
        assertEquals(90.0, bob.performAction(testAction).finalEffectiveness());
    }

    @Test
    public void testExecuteToSpecSuggestion_ReturnSameAsDocument(){

    }
}
