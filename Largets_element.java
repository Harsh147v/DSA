// import java.util.Arrays;
// public class Largets_element {
//     public static void main(String[] args) {
//         int arr[] = {2,3,1,4,2,1,5,8,6};
//         // sorting array
//         Arrays.sort(arr);
//         int largest = arr[arr.length-1];
//         System.out.println(largest);
//     }
// }



public class Largets_element{
    public static void main(String[] args) {
        int arr[] = {2,3,1,4,2,1,5,8,6};
        int max = arr[0];
        for(int i = 0; i<arr.length; i++){
            if(max<arr[i]){
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}