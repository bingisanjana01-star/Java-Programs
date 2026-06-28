class Counter {
    static String name="hello";
    int count;
    static void greet(){
        System.out.println("Good Afternoon");
    }    
}
public class Variables{
    public static void main(String[] args){
        System.out.println(Counter.name);
        Counter.greet();
    }
}