public class Sort_0_1_2_Med {
    
    public static void sort012BubbleSort(int[] arr){
        //Bubble sort
        for(int i = 0; i < arr.length; i++){
            for(int j = 1; j < arr.length - i; j++){
                if(arr[j-1]>arr[j]){
                    int temp = arr[j-1];
                    arr[j-1]=arr[j];
                    arr[j]=temp;
                }
            }
        }

    }
    public static void sort012(int[] nums){

        int i = 0;
        int nZ = 0;
        int nT = nums.length-1;

        while(i<=nT){
             if(nums[i] == 0){
                int temp = nums[i];
                nums[i] = nums[nZ];
                nums[nZ] = temp;
                i++;
                nZ++;
            } else if(nums[i] == 2){
                int temp = nums[i];
                nums[i] = nums[nT];
                nums[nT] = temp;
                nT--;
            }
            else{
                i++;
            }

        }

    }


    public static void main(String[] args) {
        int arr[] = { 0, 1, 2, 0, 2, 0, 1 };
        sort012(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

}
