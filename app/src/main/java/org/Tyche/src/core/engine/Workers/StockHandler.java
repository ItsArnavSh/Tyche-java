package org.Tyche.src.core.engine.Workers;

import java.util.HashMap;

import org.Tyche.src.entity.StockVal;
import org.Tyche.src.entity.Scheduler_Entity.PriorityBlock;
import org.Tyche.src.util.BotClock;

public class StockHandler {
    HashMap<PriorityBlock, StockVal> active_stocks;
    BotClock timer;

    public StockHandler(BotClock timer) {
        this.timer = timer;
        this.active_stocks = new HashMap<>();
    }

    boolean boot_check(PriorityBlock ticker) {
        return this.active_stocks.containsKey(ticker);
    }

    void mark_booted(PriorityBlock ticker) {
        this.active_stocks.get(ticker).bootmode = false;
    }

    boolean stale_check(PriorityBlock ticker) {
        // Todo: Write this func
        return false;

    }
}
