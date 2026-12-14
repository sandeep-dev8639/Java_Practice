
class Mobile{
    String brand;
    int price;
    static String name;

    static
    {
        name = "smartphone";
        System.out.println("static block");
        
    }
    Mobile(){
        brand = "apple";
        price= 120000;
        System.out.println("Costructor");
        System.out.println(brand +" : "+price+" : "+name);
        
    }

}

public class StaticBlock {
    public static void main(String[] args) {
        Mobile obj = new Mobile();
        obj.brand = "moto";
        obj.price= 20000;
        Mobile.name = "smart phone"; 

    }   
}
