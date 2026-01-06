package org.Tyche.src.core.engine.Scheduler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;

import org.Tyche.src.entity.CandleSize;
import org.Tyche.src.entity.TimedTask;
import org.Tyche.src.entity.Scheduler_Entity.PriorityBlock;
import org.Tyche.src.entity.StrategyEntity.StartParams;

public class LoadBalancer {
    HashMap<String, Set<CandleSize>> active_tasks;
    FunctionAlloter odin;
    PriorityQueue<TimedTask> time_queue;
    ReentrantLock lock;

    public LoadBalancer() {
        this.lock = new ReentrantLock();
        this.odin = new FunctionAlloter();
        this.time_queue = new PriorityQueue<TimedTask>();
        this.active_tasks = new HashMap<String, Set<CandleSize>>();
        Runnable bgs = () -> {
            this.background_scheduler();
        };
        Thread.ofVirtual().start(bgs);
    }

    public ArrayList<Consumer<StartParams>> give_funcs(PriorityBlock ticker, boolean boot) {
        System.out.println("Here");
        this.lock.lock();
        System.out.println("Accuired the lock");
        try {
            if (this.active_tasks.containsKey(ticker.name)) {
                System.out.println("In Here");
                return this.odin.get_size_funcs(ticker.size, boot);
            } else {
                return this.odin.get_size_funcs(ticker.size, true);
            }
        } finally {
            System.out.println("Free From " + ticker);
            this.lock.unlock();
        }
    }

    public void add_to_queue(PriorityBlock ticker) {
        var task = new TimedTask(ticker.size.get_duration_millis(), ticker);
        System.out.println("Task: " + task.run_at);
        this.lock.lock();
        try {
            this.time_queue.add(task);
        } finally {
            this.lock.unlock();

            System.out.println(ticker.name + " added to queue to roll");
        }

    }

    void add_to_dict(String ticker_name, CandleSize size) {
        this.active_tasks.computeIfAbsent(ticker_name, k -> new HashSet<>()).add(size);
    }

    void remove_from_active(String ticker, CandleSize size) {
        this.active_tasks.get(ticker).remove(size);
    }

    boolean is_active(String ticker, CandleSize size) {
        return this.active_tasks.get(ticker).contains(size);
    }

    void background_scheduler() {
        for (;;) {
            long sleep_duration = 0;
            this.lock.lock();
            System.out.println("Locked in");
            ;
            try {
                // We see if the task is ripe
                // If yes, then we pluck it from the tree...ahem the queue
                var peek_res = this.time_queue.peek();
                System.out.println("So the queue was " + peek_res);
                if (peek_res != null) {
                    System.out.println("We got a runner");
                    if (System.currentTimeMillis() >= peek_res.run_at) {
                        var task = this.time_queue.poll();

                        // We would be at this if we successfully plucked the task
                        this.add_to_dict(task.ticker.name, task.ticker.size);

                    }
                    sleep_duration = System.currentTimeMillis() - peek_res.run_at;
                }
            } finally {
                this.lock.unlock();
            }
            try {
                if (sleep_duration != 0)
                    Thread.sleep(sleep_duration);
                else
                    Thread.sleep(1000);
            } catch (Exception e) {
                System.err.print("Error in Sleeping thread");
            }
        }

    }
}