public class linearsearch {
    public static void main(String[] args) {
        int arr[] = {10, 20, 25, 40, 50};
        int key = 25;

        int found = 0;

        for(int i = 0; i < arr.length; i++){

            if(arr[i] == key){
                found = 1;
                System.out.println("Element found");
                break;
            }

        }
        if(found == 0){
            System.out.println("Element not found");
        }

    }
}
