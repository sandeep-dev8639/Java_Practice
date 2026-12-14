class Demo{
    public int add(int a , int b){
        return a+b;
    }
}

class Demo1 extends Demo{
    public int add(int a , int b){
        return a+b+1;
    }
}

class MethodOverriding{
    public static void main(String[] args) {
        Demo1 d = new Demo1();
        int res = d.add(3,4);
        System.out.println(res);
    }
}