package Multithreading;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Scheduling {
    public static void main(String[] args) {
        Runnable r1 = ()->{
            System.out.println("Some tasks");
        };
        Runnable r2 = ()->{
            System.out.println("Happy Birthday Montya");
        };

        ScheduledExecutorService exs = Executors.newSingleThreadScheduledExecutor();

        exs.schedule(r1,10, TimeUnit.SECONDS);
        exs.schedule(r2,5,TimeUnit.SECONDS);

        exs.shutdown();
    }
}
