public class copy {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};
        int copy[] = new int[arr.length];

        for(int i =0;i<arr.length;i++){
            copy[i] = arr[i];
        }
        System.out.print("original: ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.print("\ncopy: ");
        for(int j=0;j<copy.length;j++){
            System.out.print(copy[j]+" ");
        }

    }
}
