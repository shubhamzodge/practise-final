package Multithreading;

import org.w3c.dom.ls.LSOutput;

public class Shallow03 {
    public static void main(String[] args) throws CloneNotSupportedException {
        Person one = new Person("Beed","MH","411041","BARSHI NAKA","1234567890");
        City two = new City(1," tower",one);

//        System.out.println(two.name);
//        System.out.println(two.pot.pinCode);
        System.out.println(two.name);
        City c1= (City)two.clone();
        System.out.println(two.name);
        System.out.println("--------------");
        c1.name ="Pradip";
        System.out.println(two.name);
        System.out.println(c1.name);
        System.out.println("changing pincode");

        //ekacha pincode change kela ki dusryacha change hoto i.e Shallow copy
        c1.pot.pinCode="202020";
        System.out.println(two.pot.pinCode);
        System.out.println(c1.pot.pinCode);

    }
}
//City HAS-A person
//1st yala implement kar clonable la
class City implements Cloneable{
    int id;
    String name;
    Person pot;

    public City(int id, String name, Person pot) {
        this.id = id;
        this.name = name;
        this.pot = pot;
    }
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

}
class Person {
    String city;
    String state;
    String pinCode;
    String locality;
    String mobile;

    public Person(String city, String state, String pinCode, String locality, String mobile) {
        this.city = city;
        this.state = state;
        this.pinCode = pinCode;
        this.locality = locality;
        this.mobile = mobile;
    }
}
