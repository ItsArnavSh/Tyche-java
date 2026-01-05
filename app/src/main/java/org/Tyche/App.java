package org.Tyche;

import org.Tyche.src.core.engine.Scheduler.LoadBalancer;
import org.Tyche.src.core.engine.Scheduler.Scheduler;
import org.Tyche.src.core.engine.Workers.Rayon;
import org.Tyche.src.core.engine.Workers.StockHandler;
import org.Tyche.src.internal.cache.Cache;
import org.Tyche.src.internal.cache.Repository;
import org.Tyche.src.util.BotClock;

import com.typesafe.config.*;

public class App {

    public static void main(String[] args) {
        Config conf = ConfigFactory.load();
        LoadBalancer lb = new LoadBalancer();
        Scheduler sc = new Scheduler(5);
        BotClock timer = new BotClock();
        StockHandler sh = new StockHandler(timer);
        Repository repo = new Repository();
        Rayon r = new Rayon(lb, sh, sc, repo);
        r.BootThreads();
        System.out.println("The App Booted");
        r.StopServer();
    }
}
