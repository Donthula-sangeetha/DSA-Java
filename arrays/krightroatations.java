public class krightroatations {
        public static void main(String[] args) {
            int arr[] = {5, 10, 15, 20, 25, 30};
            int k = 2;
            int n = arr.length;

            k = k % n;

            for(int i = 0; i < k; i++){
                int temp = arr[n-1];

                for(int j = n-1;j>0;j--){
                    arr[j] = arr[j-1];
                }
                arr[0] = temp;
            }
            for(int s : arr){
                System.out.print(s+" ");
            }

        }
    }