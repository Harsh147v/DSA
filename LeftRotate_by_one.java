public class LeftRotate_by_one {
    public static void main(String args[]){
        int arr[] = {1,2,3,21,32,65,33};
        System.out.println("array before left rpatate by one");
       

        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+ " ");
        }
         System.out.println();
        int temp = arr[0];
        for(int i = 1; i<arr.length; i++){
            arr[i-1] = arr[i];
        }
        arr[arr.length-1] = temp;
        System.out.println("array After left rpatate by one");

        for(int i = 0; i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
