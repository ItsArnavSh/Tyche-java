package org.Tyche;

import org.Tyche.src.core.engine.Scheduler.LoadBalancer;
import org.Tyche.src.core.engine.Scheduler.Scheduler;
import org.Tyche.src.core.engine.Workers.Rayon;
import org.Tyche.src.core.engine.Workers.StockHandler;
import org.Tyche.src.util.BotClock;

import com.typesafe.config.*;

public class App {

    public static void main(String[] args) {
        Config conf = ConfigFactory.load();
        LoadBalancer lb = new LoadBalancer();
        Scheduler sc = new Scheduler(5);
        BotClock timer = new BotClock();
        StockHandler sh = new StockHandler(timer);
        Rayon r = new Rayon(lb, sh, sc);
        r.BootThreads();
        System.out.println("The App Booted");
        r.StopServer();
    }
}
