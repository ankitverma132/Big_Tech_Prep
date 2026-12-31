public class Prod_Of_Array_ExceptSelf_Mid {


    public static int[] productExceptSelf(int[] nums) {

        int mult = 1;
        int numOfZero = 0;
        for(int i = 0; i < nums.length; i++){
            mult = mult*nums[i];
            if(nums[i]==0) numOfZero++;
        }
        if(numOfZero == 1){
            mult = 1;
            for(int i = 0; i < nums.length; i++){
                if(nums[i]==0) {
                    //continue;
                } else{
                    mult = mult*nums[i];
                }
            }
        }

        int[] res = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            if(numOfZero>0){
                if(numOfZero==1&&nums[i]==0){
                    res[i] = mult;
                    continue;
                }
                res[i] = 0;
            }else{
                res[i] = mult/nums[i];
            }
        }
        return res;
    }

    public static int[] productExceptSelfPrefSuf(int[] nums) {


        int[] prefProd = new int[nums.length];
        int[] sufProd = new int[nums.length];
        prefProd[0] = 1;
        sufProd[nums.length-1] = 1;

        for(int i = 1; i < prefProd.length; i++){
            prefProd[i] = prefProd[i-1]*nums[i-1];
        }
        for(int i = sufProd.length-2; i >= 0; i--){
            sufProd[i] = sufProd[i+1]*nums[i+1];
        }

        int[] res = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            res[i] = sufProd[i]*prefProd[i];
        }
        return res;
    }


    public static void main(String[] args) {
        int arr[] = {-1,1,0,-3,3};
        int[] res = productExceptSelfPrefSuf(arr);
        for (int i = 0; i < res.length; i++) {
            System.out.println(res[i]);
        }
    }
}
