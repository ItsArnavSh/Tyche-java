package org.Tyche;

import org.Tyche.src.core.engine.Workers.Rayon;

import com.typesafe.config.*;

public class App {

    public static void main(String[] args) {
        Config conf = ConfigFactory.load();
        Rayon r = new Rayon();
       r.BootThreads(); 
       System.out.println("The answer is: " + conf.getString("Mode"));

    }
}

 