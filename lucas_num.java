
import java.util.Scanner;

public class lucas_num {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int a = 2, b = 1, c;

        for (int i = 1; i <= n; i++) {

            System.out.print(a + " ");

            c = a + b;
            a = b;
            b = c;
        }
    }
}

