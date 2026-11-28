package Multithreading;

public class Zensor {
    public static void main(String[] args) {
        Demo1 obj1 = new Demo1();
        Demo2 obj2 = new Demo2();
        obj1.start();
        obj2.start();
    }
}
class Demo1 extends Thread{
    public void run(){
        for(int i=1;i<100;i++){
            if(i%2==0){
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                   e.printStackTrace();
                }
                System.out.println("Even: "+i);
            }
        }
    }

}
class Demo2 extends Thread {
    public void run() {
        for (int i = 1; i < 100; i++) {
            if (i % 2 == 1) {
                try {
                    Thread.sleep(1000);

                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("Odd: "+ i);
            }
        }
    }
}