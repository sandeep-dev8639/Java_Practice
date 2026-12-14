public class Demo{

    public Demo() {
        System.out.println("it is constructor");
    }

    

    public void show(){
        System.out.println("it is method");
    }
}

public class Anonymous {
    public static void main(String[] args) {
        
        new Demo();

        new Demo().show();

    }

}
