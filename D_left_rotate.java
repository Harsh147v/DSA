// public class D_left_rotate {
//     public static void main(String[] args) {
//         int arr[] = {2,1,3,4,1,5,67,2};
//         int n = arr.length;
//         int d = 3;
//         int temp[] = new int[d];
//         for(int i = 0; i<d; i++){
//             temp[i] = arr[i];
//         }
//         for(int i = d; i<arr.length;i++){
//             arr[i-d] = arr[i];
//         }
//         for(int i = 0; i<d; i++){
//             arr[n-d+i] = temp[i];
//         }
//         for(int i = 0; i<arr.length;i++){
//             System.out.print(arr[i]+" ");
//         }
//     }
// }

// optimal

public class D_left_rotate{
    public static void reverse(int arr[],int l, int r){
        while(l<=r){
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++;
            r--;
        }

    }
    public static void rotate(int arr[],int n , int k){
        reverse(arr, 0, k);
        reverse(arr, k+1, n-1);
        reverse(arr, 0, n-1);
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8};
        int n = arr.length;
        int k = 2;
        rotate(arr, n, k);
        for(int i = 0; i<arr.length;i++){
        System.out.print(arr[i]+" ");
    }
}
}