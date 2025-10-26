public class Remove_duplicates {
    public static void main(String[] args) {
        int arr[] = {1,1,2,3,4,4,5,6};
        int i = 0;
        for(int j = 1; j<arr.length; j++){
            if(arr[i]!=arr[j]){
                i++;
                
            }
        }
        for(int k = 0; i<arr.length; k++){
            System.out.println(arr[k]);
        }

    }
}
