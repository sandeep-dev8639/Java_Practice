class Human {
    private int age;
    private String name;

    public int getAge() { //getter
        return age;
    }

    public void setAge(int a) { //setter
        age = a;
        System.out.println(a);
    }

    public String getName() { //getter
        return name;
    }

    public void setName(String n){ //setter
        System.out.println(n);
        name = n;
    }

}

class Encapsulation {
    public static void main(String[] args) {
        Human obj = new Human();

        // obj.age = 43;
        // obj.name = "sandeep";

        obj.setAge(20);
        obj.setName("sandeep");

        System.out.println(obj.getName() +":"+obj.getAge());
    }
}