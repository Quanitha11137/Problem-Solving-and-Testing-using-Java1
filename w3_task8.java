import java.util.Scanner;

public class SeriesNthElement {
    public static int nthElement(int n) {
        int result = 1; // starting element
        for (int i = 1; i < n; i++) {
            result *= 2; // series rule, change according to the pattern
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(nthElement(n));
        sc.close();
    }
}
