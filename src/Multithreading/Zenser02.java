package Multithreading;

public class Zenser02 {
    public static void main(String[] args) {
        //passing thread name through constructor
    Thread t1 = new Thread(()->{
        for(int i=1;i<30;i++){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if(i%2==0){
                System.out.println(Thread.currentThread().getName()+":"+i);
            }
        }
    },"Even Thread ");

    Thread t2 = new Thread(()->{
        for(int i=1;i<=30;i++){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if(i%2==1){
                System.out.println(Thread.currentThread().getName()+": "+i);
            }
        }
    },"Odd thread ");

        t1.start();
        t2.start();
}}
