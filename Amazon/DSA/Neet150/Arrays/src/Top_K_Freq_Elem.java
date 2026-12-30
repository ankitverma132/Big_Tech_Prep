import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.*;
import java.util.stream.Collectors;

public class Top_K_Freq_Elem {

    public static int[] topKFreqElemJava8(int[] nums, int k){
        HashMap<Integer, Integer> map = new HashMap<>();

            for(int n : nums){
                if(map.containsKey(n)){
                    map.put(n, map.get(n)+1);
                } else{
                    map.put(n,1);
                }
            }
        LinkedHashMap<Integer, Integer> sortedByValue = map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).collect(Collectors.toMap(
                Map.Entry::getKey, Map.Entry::getValue, (oldVal, newVal) -> oldVal, LinkedHashMap::new));;

         int[] res = new int[k];
         int i=0;
         for(Map.Entry entry : sortedByValue.entrySet()){
             if(i==k){
                 return res;
             }
             res[i]= (int) entry.getKey();
             i++;
         }
         return res;

    }


    public static int[] topKFreqElemHeap(int[] nums, int k){

        HashMap<Integer, Integer> map = new HashMap<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int n : nums){
            if(map.containsKey(n)){
                map.put(n, map.get(n)+1);
            } else{
                map.put(n,1);
            }
        }

        ArrayList<Integer>[] arl = new ArrayList[nums.length];
        for(Map.Entry entry : map.entrySet()){
            pq.add((int) entry.getValue());
            int freqIndex = (int) entry.getValue()-1;
            if(arl[freqIndex] != null){

                arl[freqIndex].add((Integer) entry.getKey());

            } else{
                ArrayList<Integer> al = new ArrayList<>();
                al.add((Integer) entry.getKey());
                arl[freqIndex] = al;
            }
        }
        int[] res = new int[k];
        int i = 0;
        while(i<k){
            int poll = pq.poll();
           ArrayList<Integer> val = arl[poll-1];
           if(val!=null){

               for(int n : val){
                   res[i] = n;
                   i++;

               }
           }
            arl[poll-1] = null;
        }
        return res;

    }

    public static void main(String[] args) {

        int[] arr1= {1,1,1,2,2,3};
        int[] arr2= {1};
        int[] arr3= {1,2,1,2,1,2,3,1,3,2};
        int[] arr4= {4,4,4,4,4,2,2,3};
        int[] arr5= {3,2,3,1,2,4,5,5,6,7,7,8,2,3,1,1,1,10,11,5,6,2,4,7,8,5,6};
        for (int num : topKFreqElemHeap(arr1, 2)) {
            System.out.print(num + " ");
        }
        System.out.println();
        for (int num : topKFreqElemHeap(arr2, 1)) {
            System.out.print(num + " ");
        }
        System.out.println();
        for (int num : topKFreqElemHeap(arr3, 2)) {
            System.out.print(num + " ");
        }
        System.out.println();
        for (int num : topKFreqElemHeap(arr4, 2)) {
            System.out.print(num + " ");
        }
        System.out.println();
        for (int num : topKFreqElemHeap(arr5, 10)) {
            System.out.print(num + " ");
        }
    }
}
