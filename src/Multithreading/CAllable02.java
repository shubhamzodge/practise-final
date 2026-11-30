package Multithreading;

import java.util.concurrent.*;

public class CAllable02 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Callable<String> ca1 = ()->{
            return "Hello Beed";
        };
        ExecutorService ex1 = Executors.newSingleThreadExecutor();

        Future<String> str=ex1.submit(ca1);

        System.out.println(str.get());
        ex1.shutdown();
    }
}
