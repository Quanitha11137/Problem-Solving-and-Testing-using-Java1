import java.util.Scanner;

public class AlternateAddSub {

    public static int alternateSum(int n) {
        int result = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                result -= i; // subtract even
            } else {
                result += i; // add odd
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(alternateSum(n));
        sc.close();
    }
}
