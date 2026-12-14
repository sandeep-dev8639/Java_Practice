public class Stringss {
    public static void main(String[] args) {
        String name = "sandeep";
        System.out.println(name);

        System.out.println("hello " + name);

        name = name + " kumar" ; 
        System.out.println(name);

        System.out.println(name.charAt(0));
        System.out.println(name.charAt(1));
        System.out.println(name.charAt(5));

        System.out.println(name.concat(" raddy"));
       
        String s = "Hello";
        s = s + " World";
        System.out.println(s);

        StringBuilder sd = new StringBuilder("Hello");
        sd.append(" World");

        System.out.println(sd);
    }
}
