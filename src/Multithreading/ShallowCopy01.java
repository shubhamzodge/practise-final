package Multithreading;

public class ShallowCopy01 {
    public static void main(String[] args) throws CloneNotSupportedException {
        Actress ac = new Actress("Madhura");
        Actress ac2 = (Actress) ac.clone();

        ac.name="Katrina";
        System.out.println(ac.name);
        System.out.println(ac2.name);

    }
}
class Actress implements Cloneable{
    String name ;
    public Actress(String name){
        this.name = name;
    }
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
