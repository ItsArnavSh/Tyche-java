package org.Tyche.src.core.engine.Workers;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//We are using platform threads in java
public class Rayon {
    public
    int cores;
    ExecutorService executor;
   public void BootThreads(){
    Runnable process = ()->{ThreadTask();};
    this.cores = Runtime.getRuntime().availableProcessors();    
    this.executor = Executors.newFixedThreadPool(cores); 
    System.out.print(cores);
    for(int i=0;i<cores;i++){
       executor.submit(process); 
    } 
   }
   private void ThreadTask(){
    System.out.println("Hello From Core"); 
   }
   public void StopServer(){
    this.executor.shutdown();
   }
}
