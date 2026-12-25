public class removeduplicates {
    public static void main(String[] args) {
        int[] arr = {4, 6, 4, 8, 6, 4, 10, 8};
        boolean[] b = new boolean[arr.length];
        for(int i = 0;i < arr.length; i++){
           if(b[i]){
               continue;
           }
            System.out.print(arr[i]+ " ");

            for(int j = i +1; j < arr.length;j++) {
                if (arr[i] == arr[j]) {
                    b[j] = true;
                }

            }       }
    }
}
