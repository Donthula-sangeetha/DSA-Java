public class countofeachele {
    public static void main(String[] args) {
        int[] arr = {4, 6, 4, 8, 6, 4, 10, 8};
        boolean[] b = new boolean[arr.length];
        for(int i=0;i<arr.length;i++){
           if(b[i] == true){
               continue;
           }
           int count  = 1;
           for(int j = i+1; j < arr.length;j++){
               if(arr[i] == arr[j]){
                   count++;
                   b[j] = true;
               }
           }
           System.out.println(arr[i] + "->" + count);
        }
    }
}
