package Multithreading;

import java.util.concurrent.Callable;

public class CAllable01 {
    public static void main(String[] args) throws Exception {
        Callable<String> c = ()->{
            return "Hello";
        };
        System.out.println(c.call());

    }
}
