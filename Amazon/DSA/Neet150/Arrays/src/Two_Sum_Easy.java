import java.util.*;

public class Two_Sum_Easy {
    public static int[] twoSumBruteForce(int[] nums, int target){

        //Brute force

        for(int i = 0; i < nums.length; i++){
            for(int j = i+1; j < nums.length; j++){
                if(nums[i]+nums[j] == target){
                    int[] res= {i,j};
                    return res;
                }
            }
        }


        return null;
    }
    public static int[] twoSum(int[] nums, int target){

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            if(map.containsKey(target - nums[i])){
                    return new int[]{map.get(target - nums[i]), i};
            } else{
                map.put(nums[i], i);
            }
        }

        return null;
    }


    public static void main(String[] args) {

        int[] arr1= {2,7,11,15};
        int[] arr2= {3,2,4};
        for (int num : twoSum(arr1, 9)) {
            System.out.print(num + " ");
        }
        System.out.println();
        for (int num : twoSum(arr2, 6)) {
            System.out.print(num + " ");
        }
    }


}
