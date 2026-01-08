import java.util.PriorityQueue;
import java.util.Collections;
public class KthSmallestHeap{
    public static int findKthSmallest(int[]arr,int k){
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
           for(int nums:arr){
            maxHeap.add(nums);
            if(maxHeap.size()>k){
                maxHeap.poll();
            }
           }
           return maxHeap.peek();
    }
    public static void main(String[] args){
        int [] arr ={1,4,3,5,7,9};
        int k = 4;
        int result =findKthSmallest(arr,k);
        System.out.println("the" + k + "th smallest integer is:" + result);
    }
}