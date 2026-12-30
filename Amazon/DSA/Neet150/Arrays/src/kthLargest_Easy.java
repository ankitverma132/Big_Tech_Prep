import java.util.PriorityQueue;

public class kthLargest_Easy {

    public static int kthLargest(int[] arr, int k){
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
        return pq.poll();



    }



    public static void main(String[] args) {

        int[] arr1= {3,2,3,1,2,4,5,5,6};
        int[] arr2= {3,2,3,1,2,4,5,5,6};
        System.out.println(kthLargest(arr1, 4));
        System.out.println(kthLargest(arr2, 4));

    }
}
