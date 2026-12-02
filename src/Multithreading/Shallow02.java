package Multithreading;

public class Shallow02 {
    public static void main(String[] args) {
        Address add = new Address("pune","MH","431122","Swarajya nager","7894561230");
        Laptop L1 = new Laptop(05,"Hp",add);

        System.out.println(L1.name);
        System.out.println(L1.add.pinCode);

    }
}
//Laptop Has-A charger
class Laptop{
    int id;
    String name;
    Address add;

    public Laptop(int id, String name, Address add) {
        this.id = id;
        this.name = name;
        this.add = add;
    }
}
class Address{
    String city;
    String state;
    String pinCode;
    String locality;
    String mobile;

    public Address(String city, String state, String pinCode, String locality, String mobile) {
        this.city = city;
        this.state = state;
        this.pinCode = pinCode;
        this.locality = locality;
        this.mobile = mobile;
    }
}
