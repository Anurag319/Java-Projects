package com.learnmultithread.ThreadPools.ExecutorFramework;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecution {

    public static void main(String[] args) {


        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        ScheduledExecutorService scheduler2 = Executors.newScheduledThreadPool(1);
        ScheduledExecutorService scheduler3 = Executors.newScheduledThreadPool(1);

        // 4. newCachedThreadPool is already sees if a thread is being utilized for 60 seconds by default and get kill if not
        // so utilized the same thread
        // better for many short lived asynchronous tasks

        // 1. Simply executed after 5 second and on shutdown, it got shutdown
        // here task goes to queue and executes simple but in point 2
        scheduler.schedule(()-> System.out.println("Task executed after 5 second delay !"),5, TimeUnit.SECONDS);
        scheduler.shutdown();

        // 2. ScheduleAtFixedRate (runs at every 5 seconds)
        // as you shutdown directly, so it may happen task doesn;t come to queue

        scheduler2.scheduleAtFixedRate(()-> System.out.println("Task executed after every 5 seconds !"),
                5,
                5,
                TimeUnit.SECONDS);

        // so scheduler another task to complete above scheduled task

        scheduler2.schedule(()->{
            System.out.println("Initiating shutdown");
            scheduler2.shutdown();
        }, 20, TimeUnit.SECONDS);


        // 3. ScheduleWithFixedDelay(); - it will start next task after delay time of completion of previous task

        scheduler3.scheduleWithFixedDelay(() -> System.out.println("Task executed after every 4 seconds"),
                4,
                4,
                TimeUnit.SECONDS);

        scheduler3.schedule(()->{
            System.out.println("Initiating shutdown");
            scheduler3.shutdown();
        }, 20, TimeUnit.SECONDS);

    }
}
