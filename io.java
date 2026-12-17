
import java.util.Scanner;

public class io {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        String octal = "";

        while (num > 0) {
            int rem = num % 8;
            octal = rem + octal;
            num = num / 8;
        }

        System.out.println(octal);
    }
}

