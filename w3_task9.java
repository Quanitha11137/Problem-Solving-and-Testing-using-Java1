import java.util.Scanner;

public class GetCodeThroughStrings {

    public static String getCode(String s) {
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            int ascii = (int) s.charAt(i);
            code.append(ascii);
        }
        return code.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(getCode(str));
        sc.close();
    }
}
