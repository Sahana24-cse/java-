import java.util.Scanner;

public class swap {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            int a = sc.nextInt();
            int b = sc.nextInt();

            int temp = a;
            a = b;
            b = temp;

            System.out.println("After swapping:");
            System.out.println("a = " + a);
            System.out.println("b = " + b);
        }
    }
}