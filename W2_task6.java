public class DigitCount {
    public static void main(String[] args) {
        int n = 123456;
        int count = 0;

        while (n != 0) {
            count++;
            n /= 10;
        }

        System.out.println(count);
    }
}
