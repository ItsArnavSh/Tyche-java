package org.Tyche.src.core.engine.Scheduler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Consumer;

import org.Tyche.src.entity.CandleSize;
import org.Tyche.src.entity.StrategyEntity.StartParams;

public class FunctionAlloter {
    HashMap<CandleSize, ArrayList<Consumer<StartParams>>> boot_func;
    HashMap<CandleSize, ArrayList<Consumer<StartParams>>> roll_func;

    FunctionAlloter() {
        this.boot_func = new HashMap<CandleSize, ArrayList<Consumer<StartParams>>>();
        this.roll_func = new HashMap<CandleSize, ArrayList<Consumer<StartParams>>>();
        // Todo: Insert the functions from here
    }

    ArrayList<Consumer<StartParams>> get_size_funcs(CandleSize size, boolean boot) {
        if (boot)
            return this.boot_func.get(size);
        else
            return this.roll_func.get(size);
    }
}
