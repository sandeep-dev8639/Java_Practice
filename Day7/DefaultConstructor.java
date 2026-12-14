public class Demo1 {
    Demo1(int x, int y) {
        System.out.println(x + y); // parameterized
    }

    Demo1() {
        System.out.println("i am Constructor"); //default
    }
}

public class DefaultConstructor {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        Demo1 ob = new Demo1(a, b);
        Demo1 ob1 = new Demo1();
    }
}
