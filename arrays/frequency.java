public class frequency {
    public static void main(String args[]){
        int[] arr = {2, 5, 2, 8, 2, 10, 2};
        int c = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 2){
                c++;
            }
        }
        System.out.println(c);
    }
}
