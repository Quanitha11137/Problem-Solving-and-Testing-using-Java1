
import java.util.Scanner;

public class MainIndex {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		int [] arr = {10,20,30,40,50};
		
		System.out.println("enter index:");
		int index = sc.nextInt();

        System.out.println(arr[index]);

	}

}
