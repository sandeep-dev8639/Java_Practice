class A{
   
    public A(){
        super();
        System.out.println("it is A");
    }

    public A(int a){
        this();
        System.out.println("it is A with : "+a);
    }

}
class B extends A{
    public B(){
        super();
        System.out.println("it is B");
    }
    public B(int a){
        super(5);
        System.out.println("it is B with : "+a);
    }
}



public class Super_This {
    public static void main(String[] args) {
        B b = new B(4);
    }
}
