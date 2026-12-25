import java.util.Scanner;
public class secondlargest {
    public static void main(String[] args) {
        int[] arr = {30, 10, 50, 20, 40};

       int min = Integer.MAX_VALUE;
       int sec = Integer.MAX_VALUE;

       for (int i = 0; i < arr.length; i++) {
            if(arr[i] < min){
                sec = min;
                min = arr[i];
            }else if(arr[i] < sec && arr[i] != min){
                sec = arr[i];
            }

       }
       System.out.println(sec);
    }

}
