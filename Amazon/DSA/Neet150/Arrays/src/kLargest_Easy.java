import java.util.PriorityQueue;

public class kLargest_Easy {

    public static int[] kLargest(int[] arr, int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i = 0; i < k; i++){
            pq.add(arr[i]);
        }
        for(int i = k; i < arr.length; i++){
            if(pq.peek()<arr[i]){
                pq.poll();
                pq.add(arr[i]);
            }
        }
        int[] res = new int[k];
        for(int i = 0; i < k; i++){
            res[i] = pq.poll();
        }
        return res;

    }
    public static void main(String[] args) {
        int[] arr1= {3,2,3,1,2,4,5,5,6};
        System.out.println();
        for (int num : kLargest(arr1, 4)) {
            System.out.print(num + " ");
        }
    }
}
