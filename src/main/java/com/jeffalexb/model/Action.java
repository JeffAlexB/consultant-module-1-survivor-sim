package com.jeffalexb.model;

import com.jeffalexb.actions.ActionResult;
import com.jeffalexb.classes.Survivor;

public interface Action {
    String getName();
    ActionResult execute(Survivor survivor);
}
