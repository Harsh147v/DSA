public class Move_all_0_at_end {
    public static void main(String[] args) {
        int arr[] = {1,2,0,3,0,1,2,0,1,9,1,0};
        int j = -1;
        for(int i = 0; i<arr.length; i++){
            if(arr[i]==0){
                j = i;
                break;
            } if(j == -1){
                for(int k = 0; k<arr.length; k++){
                    System.out.print(arr[i]+" ");
                }
            }
        }System.out.println();
        for(int i = j+1; i<arr.length; i++){
            if(arr[i]!=0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
        System.out.print("after moving all zero at the end");

        for(int l = 0; l<arr.length;l++){
            System.out.print(arr[l]+" ");
        }
    }
}
