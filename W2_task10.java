import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        int n = s.length();
        int totalSum = 0;

        for (int i = 0; i < n; i++) {
            int digitSum = 0;

            for (int j = 0; j < n; j++) {
                digitSum += s.charAt(j) - '0';
            }

            totalSum += digitSum;
            s = s.substring(1) + s.charAt(0);
        }

        System.out.println(totalSum);
    }
}
