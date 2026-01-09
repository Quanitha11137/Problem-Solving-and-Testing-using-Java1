@FunctionalInterface
interface PalindromeChecker {
    boolean check(int num);
}

public class PalindromeDemo {
    public static boolean isPalindrome(int num) {
        int original = num;
        int reversed = 0;

        while (num > 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }

        return original == reversed;
    }

    public static void main(String[] args) {
        // Method reference to isPalindrome
        PalindromeChecker checker = PalindromeDemo::isPalindrome;

        int number1 = 121;
        int number2 = 123;

        System.out.println(number1 + " is palindrome? " + checker.check(number1));
        System.out.println(number2 + " is palindrome? " + checker.check(number2));
    }
}