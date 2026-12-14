class Student{
    private String name;
    private int age;
    private String rollno;


    public void setName(){
        name = "sandeep";
    }

    public void setAge(){
        age = 20;
    }

    public void setrollNo(){
        rollno = "5E1";
    }

    public void getter(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(rollno);
    }
}

public class EncapTask {
    public static void main(String[] args) {
        Student st = new Student();
        st.setName();
        st.setAge();
        st.setrollNo();
    }
}
