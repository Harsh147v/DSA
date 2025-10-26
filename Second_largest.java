public class Second_largest {
    public static void main(String[] args) {
        int arr[] = {2,1,1,3,4,2,5,9,7,6,5,4};
        int large = Integer.MIN_VALUE;
        int slarge = Integer.MAX_VALUE;
        for(int i = 0; i<arr.length;i++){
            if(arr[i]>large){
                slarge = large;
                large = arr[i];
            }
            else if(arr[i]>slarge && arr[i]!= large){
                slarge = arr[i];
            }
        }
        System.out.println(slarge);
    }
}
