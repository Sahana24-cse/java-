/*
import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int count = 0;

        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }

        if (count == 2) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }
    }
}
 */

//palindrome
/* 
import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int original = n;
        int rev = 0;

        while (n > 0) {
            int rem = n % 10;

            rev = rev * 10 + rem;

            n = n / 10;
        }

        if (original == rev) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
*/

//armstrong
/* 
import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int temp = n;
        int sum = 0;

        while (temp > 0) {
            int rem = temp % 10;
            sum = sum + (rem * rem * rem);
            temp = temp / 10;
        }

        if (sum == n) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not Armstrong");
        }
    }
}

*/

//adam number
import java.util.Scanner;

public class adam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int square1 = n * n;

        int rev = 0;
        int temp = n;

        while (temp > 0) {
            int rem = temp % 10;
            rev = rev * 10 + rem;
            temp = temp / 10;
        }

        int square2 = rev * rev;

        int revSquare = 0;

        while (square2 > 0) {
            int rem = square2 % 10;
            revSquare = revSquare * 10 + rem;
            square2 = square2 / 10;
        }

        if (square1 == revSquare) {
            System.out.println("Adam Number");
        } else {
            System.out.println("Not Adam Number");
        }
    }
}