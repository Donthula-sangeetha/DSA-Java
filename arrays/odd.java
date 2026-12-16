public class odd {
        public static void main(String[] args) {
            int[] arr = {1, 4, 7, 8, 11, 12};
            int odd = 0;
            for(int i = 0; i < arr.length; i++){
                if(arr[i] % 2 != 0){
                    odd++;

                }
            }
            System.out.println(odd);
        }
    }


