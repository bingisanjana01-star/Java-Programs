import java.util.Arrays;
public class Functions {
    static void change(int[] l){
        l[0] = 60;
    }
    public static void main(String[] args){
        int[] a = {1,2,3,4,5};
        change(a);
        System.out.println(a[0]);
        System.out.println(Arrays.toString(a));
    }
}