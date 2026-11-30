package Multithreading;

public class Volatile01 {
    public static void main(String[] args) {
        System.out.println("demo is printing");
        SharedResource01 sr = new SharedResource01();
        Thread tF= new Thread(()->{
            sr.reader();
        });
        Thread tW = new Thread(()->{
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            sr.write();
        });
        tF.start();
        tW.start();


    }
}
class SharedResource01{
    volatile boolean flag= true;
    public void reader(){
        while(flag){

        }
        System.out.println("reader stopped");
    }
    public void write(){
        flag = false;
    }
}
