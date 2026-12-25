public class missingnums {
    public static void main(String[] args){
        int[] arr = {5, 2, 1, 6, 3};

        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            sum += arr[i];
        }
        int n = arr.length + 1;
        n  = n*(n+1)/2;

        int mis =n - sum;
        System.out.println(mis);
    }
}
