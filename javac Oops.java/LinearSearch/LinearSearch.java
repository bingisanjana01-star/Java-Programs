public class LinearSearch{
    static int linearSearch(int[] arr,int target){
        for (int i = 0; i < arr.length; i++){
            if(arr[i]==target)
                 return 1;
        }
        return -1;
    }
    public static void main(String[] args){
        int[] arr = {9,3,5,6,8,2,15,12};
        System.out.println(linearSearch(arr,123));
    }
}