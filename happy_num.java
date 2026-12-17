
import java.util.Scanner;

public class happy_num {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int num = n;

        while (num != 1 && num != 4) {

            int sum = 0;

            while (num > 0) {
                int rem = num % 10;
                sum = sum + rem * rem;
                num = num / 10;
            }

            num = sum;
        }

        if (num == 1) {
            System.out.println("Happy Number");
        } else {
            System.out.println("Not a Happy Number");
        }
    }
}
