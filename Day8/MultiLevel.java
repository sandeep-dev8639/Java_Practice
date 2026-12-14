class Calc{
    public void add(int a,int b){
        System.out.println(a+b);
    }

    public void sub(int c,int d){
        System.out.println(c-d);
    }

}

class AdvCalc extends Calc{
    public void mul(int e,int f){
        System.out.println(e*f);
    }

    public void div(int g,int h){
        System.out.println(g+h);
    }

}

class VeryAdvCalc extends AdvCalc{
    public void power(double i,double j){
        System.out.println(Math.pow(i,j));
    }
}

public class MultiLevel {
    public static void main(String[] args) {
        VeryAdvCalc ad = new VeryAdvCalc();
        ad.add(10,20);
        ad.sub(10,20);
        ad.mul(10,20);
        ad.div(10,20);
        ad.power(4,2);
    }    
}
