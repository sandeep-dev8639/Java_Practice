class Animal{
    void  sound(){
        System.out.println("Animal make sound");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog id barking");
    }
}

class OverRiding{
    public static void main(String[] args) {
        
        Dog dg = new Dog();
        
        dg.sound();
    }
}