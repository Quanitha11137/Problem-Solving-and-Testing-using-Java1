@FunctionalInterface
interface LastDigitSum {
 int compute(int a, int b);
}

class DigitHelper {
 public static int addLastDigits(int x, int y) {
     int lastX = x % 10;
     int lastY = y % 10;
     return lastX + lastY;
 }
}

public class App {
 public static void main(String[] args) {
    LastDigitSum sumOperation = DigitHelper::addLastDigits;

     int num1 = 987;
     int num2 = 654;

     int result = sumOperation.compute(num1, num2);

     System.out.println("Sum of last digits: " + result);
 }
}


