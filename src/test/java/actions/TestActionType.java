package actions;


import org.junit.Test;
import com.jeffalexb.actions.ActionType;

import static org.junit.jupiter.api.Assertions.*;

public class TestActionType {
    @Test
    public void TestActionType_VerifyType(){
        // assert
        assertEquals(ActionType.Attack, ActionType.valueOf("Attack"));
    }

    @Test
    public void TestActionType_VerifyFalse(){
        // assert
        assertNotEquals(ActionType.Attack, ActionType.valueOf("Disable"));
    }
}
/*
* Verify that ActionType.valueOf("ATTACK") works and matches ActionType.ATTACK.
* Optional: check that ActionType.values() contains the expected count.*/
