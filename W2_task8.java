import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalLevels = sc.nextInt();   // input1
        int headWeight = sc.nextInt();    // input2
        int increment = sc.nextInt();     // input3

        int totalWeight = 0;
        int currentWeight = headWeight;

        for (int level = 1; level <= totalLevels; level++) {
            totalWeight += level * currentWeight;
            currentWeight += increment;
        }

        System.out.println(totalWeight);
    }
}
