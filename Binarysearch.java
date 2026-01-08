public class Binarysearch {
	public static int binarysearch(int[]arr,int target) {
		int n =arr.length;
		int left = 0;public
		int right = n-1;
		while(left<=right) {
			int mid = left+(right-left)/2;
			if(arr[mid]==target) {
				return mid;
			}
			if(arr[mid]<target) {
				left = mid+1;
			}
			else {
				right = mid-1;
			}
			
		}
		return -1;
		
	}

	public static void main(String[] args) {
		 int[] arr = {2, 5, 8, 12, 16, 23, 38, 56};
	        int target = 16;

	        int result = binarysearch(arr, target);

	        if (result == -1) {
	            System.out.println("Element not found");
	        } else {
	            System.out.println("Element found at index: " + result);
	        }
	    }
		

	}
