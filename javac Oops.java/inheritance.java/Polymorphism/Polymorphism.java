class Maths{
    int calc(int a,int b){
        return a*b;
    }
    int calc(int a,int b,int c){
        return a+b+c;
    }
    double calc(double a,double b){
        return a-b;
    }
}
public class Polymorphism {
    public static void main(String[]args) {
        Maths m = new Maths();
        System.out.println(m.calc(8,9));
        System.out.println(m.calc(3,5,9));
        System.out.println(m.calc(5.6,7.8));
    }
}
