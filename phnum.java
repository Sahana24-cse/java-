
import java.util.Scanner;

public class phnum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String num = sc.next();

        String a = num.substring(0, 3);
        String b = num.substring(3, 6);
        String c = num.substring(6, 10);

        System.out.println(a + "-" + b + "-" + c);
    }
}
