import java.lang.reflect.Array;
import java.util.*;
// 128. Longest Consecutive Sequence

public class Long_Cons_Seq_Med {


    public static int longestConsecutiveBruteForce(int[] nums) {

        Arrays.sort(nums);
        int longestLen = 1;
        for (int i = 0; i < nums.length; i++) {
            int seqLen = 1;
            int j = i;
            int k = i + 1;
            while (j < nums.length && k < nums.length) {
                if (nums[k] - nums[j] == 1) {
                    seqLen = seqLen + 1;
                    if (seqLen > longestLen) {
                        longestLen = seqLen;
                    }
                    j = k;
                    k = k + 1;
                } else {
                    k++;
                }

            }
        }
        return longestLen;
    }

    public static int longestConsecutiveBruteForce2(int[] nums) {

        Arrays.sort(nums);
        int longestLen = 1;
        int i = 0;
        while (i < nums.length) {
            int seqLen = 1;
            int j = i;
            int k = i + 1;
            while (j < nums.length && k < nums.length) {
                if (nums[k] - nums[j] == 1) {
                    seqLen = seqLen + 1;
                    if (seqLen > longestLen) {
                        longestLen = seqLen;
                    }
                    i = i + 1;
                    j = k;
                    k = k + 1;
                } else if (nums[k] == nums[j]) {
                    k++;
                } else {
                    i = k;
                    j = i;
                    k = i + 1;
                }

            }
            if (k >= nums.length) {
                break;
            }
        }
        return longestLen;
    }

    public static int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }

        HashMap<Integer, Boolean> map = new HashMap<>();
        for (int n : nums) {
            if (!map.containsKey(n)) {
                map.put(n, false);
            }
        }
        int longestLen = 1;

        for (int n : nums) {
            int len = 1;
            int rightNum=n + 1;
            while(map.containsKey(rightNum) && !map.get(n)){
                map.put(rightNum, true);
                len = len+1;
                rightNum++;
            }
            int leftNum=n - 1;
            while(map.containsKey(leftNum) && !map.get(n)){
                map.put(leftNum, true);
                len = len+1;
                leftNum--;
            }
            if(len>longestLen){
                longestLen=len;
            }
        }

        return longestLen;
    }

    public static void main(String[] args) {
        int arr[] = {100,4,200,1,3,2};
        System.out.println(longestConsecutive(arr));

    }
}
