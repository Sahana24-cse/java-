import java.util.Scanner;

public class odd_even_count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int odd = 0;
        int even = 0;

        while (n > 0) {
            int rem = n % 10;

            if (rem % 2 == 0) {
                even++;
            } else {
                odd++;
            }

            n = n / 10;
        }

        System.out.println("Odd = " + odd);
        System.out.println("Even = " + even);
    }
}