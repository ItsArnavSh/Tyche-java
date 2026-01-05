package org.Tyche.src.entity;

import org.Tyche.src.entity.Scheduler_Entity.PriorityBlock;

public class TimedTask {
    public long run_at;
    public PriorityBlock ticker;

    public TimedTask(long run_at, PriorityBlock ticker) {
        this.run_at = run_at;
        this.ticker = ticker;
    }
}
