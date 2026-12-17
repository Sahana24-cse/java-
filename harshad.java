
import java.util.Scanner;

public class harshad {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int num = n;
        int sum = 0;

        while (num > 0) {

            int rem = num % 10;
            sum = sum + rem;
            num = num / 10;
        }

        if (n % sum == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not a Harshad Number");
        }
    }
}
