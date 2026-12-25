public class kleftroatation {
    public static void main(String[] args) {
        int arr[] = { 5, 10, 15, 20, 25, 30};
        int k = 3;
        int n = arr.length;
        k = k % n;

        for(int i = 0; i < k; i++){
            int temp = arr[0];

            for(int j = 0; j < n-1; j++){
                arr[j] = arr[j+1];
            }
            arr[n-1] = temp;
        }
        for(int x : arr){
            System.out.print(x+" ");
        }
    }
}
