/* static variables are called by their class name not with their objects 
but by using objects also we can call but avoid it. */

class Mobile{
    String brand;
    int price;
    static String name;

    public void show(){
        System.out.println(brand +" : "+price+" : "+name);
    }
}

public class StaticKey{
    public static void main(String[] args) {
        Mobile obj = new Mobile();
        obj.brand = "moto";
        obj.price= 20000;
        obj.name = "smart phone"; //static variable called by using object

        Mobile obj1 = new Mobile();
        obj1.brand = "oppo";
        obj1.price= 30000;
        Mobile.name = "phone"; // static variable called by using class name

        Mobile obj2 = new Mobile();
        obj2.brand = "nokia";
        obj2.price= 4000;
        Mobile.name = "smart phone";

        obj.show();
        obj1.show();
        obj2.show();

    }
}