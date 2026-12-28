//https://leetcode.com/problems/contains-duplicate/
//Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.
//
//
//
//Example 1:
//
//Input: nums = [1,2,3,1]
//
//Output: true
//
//Explanation:
//
//The element 1 occurs at the indices 0 and 3.
//
//Example 2:
//
//Input: nums = [1,2,3,4]
//
//Output: false
//
//Explanation:
//
//All elements are distinct.
//
//Example 3:
//
//Input: nums = [1,1,1,3,3,4,3,2,4,2]
//
//Output: true
//
//

import java.util.*;

 class ContainsDuplicate_Easy {
     public static boolean containsDuplicate(int[] nums) {

        Map<Integer, Integer> frq = new HashMap<>();
        boolean containDup = false;
        for(int i = 0; i < nums.length; i++){
            if(frq.containsKey(nums[i])){
                frq.put(nums[i], frq.get(nums[i])+1);
                containDup = true;
            }else{
                frq.put(nums[i], 1);
            }

        }
        return containDup;
    }
     public static boolean containsDuplicateInPlace(int[] nums) {
         boolean containDup = false;
         Arrays.sort(nums);
         if(nums.length == 1)
             return false;

         int i = 0;
         int j = 1;

         while(j<nums.length){
             if(nums[i] == nums[j]){
                 return true;
             }
             i++;
             j++;
         }

         return containDup;
     }
     public static void main(String[] args) {
         System.out.println(containsDuplicate(new int[]{1, 2, 3, 1})); // true
         System.out.println(containsDuplicate(new int[]{1, 2, 3, 4})); // false
         System.out.println(containsDuplicateInPlace(new int[]{1, 2, 3, 1})); // true
         System.out.println(containsDuplicateInPlace(new int[]{1, 2, 3, 4})); // false
     }
}
