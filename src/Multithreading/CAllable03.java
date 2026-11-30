package Multithreading;

import java.util.concurrent.*;

public class CAllable03 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Callable<Integer> ca3= ()->{
            Thread.sleep(7000);
            return 10+20;
        };
        Callable<Integer>ca4 = ()->{
            Thread.sleep(2000);
            return 100+500;
        };
        ExecutorService one = Executors.newFixedThreadPool(2);
        System.out.println("getting the values");

        Future<Integer> first=one.submit(ca3);
        Future<Integer> second = one.submit(ca4);

        System.out.println(first.get());
        System.out.println(second.get());
        one.shutdown();
    }
}
