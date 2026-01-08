import java.util.Arrays;
public class KthSmallest {
	public static int findKthSmallest(int[]arr,int k) {
		Arrays.sort(arr);
		return arr[k-1];
		
	}

	public static void main(String[] args) {
		int[]arr = {7,4,3,9,6,7};
		int k = 3;
		int result = findKthSmallest(arr,k);
		
		System.out.println("the"+ k + "th smallest integer is:" +result);
	}

}
