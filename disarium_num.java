
import java.util.Scanner;

public class disarium_num {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int num = n;
        int count = 0;
        int sum = 0;

        // Count number of digits
        int temp = num;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        // Calculate Disarium sum
        while (num > 0) {

            int rem = num % 10;
            int power = 1;

            for (int i = 1; i <= count; i++) {
                power = power * rem;
            }

            sum = sum + power;

            count--;
            num = num / 10;
        }

        if (sum == n) {
            System.out.println("Disarium Number");
        } else {
            System.out.println("Not a Disarium Number");
        }
    }
}
