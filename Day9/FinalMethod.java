class B {
    final void add(int a, int b) {
        System.out.println(a + b);
    }

    void sub(int a, int b) {
        System.out.println(a - b);
    }
}

class C extends B {

    void mul(int a, int b) {
        System.out.println(a * b);
    }
}

public class FinalMethod {

    public static void main(String[] args) {
        C cd = new C();
        cd.add(10, 20);
        cd.sub(10, 20);
        cd.mul(10, 20);
    }

}
