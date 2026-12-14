class Computer{
    public void show(){
        System.out.println("it is a computer");
    }
}

class Laptop extends Computer{
    public void show(){
        System.out.println("Laptop is also a computer");
    }
}

class Tabs extends Computer{
    public void show(){
        System.out.println("Tab is also a computer");
    }
}

public class DynamiccDispatch {
    public static void main(String[] args) {
        
        Computer com = new Computer();
        com.show();

        com = new Laptop();
        com.show();

        com = new Tabs();
        com.show();

    }
}
