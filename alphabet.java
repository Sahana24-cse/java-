import java.util.Scanner;

public class alphabet {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            char ch = sc.next().charAt(0);

            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                System.out.println("Alphabet");
            }
            else {
                System.out.println("Not Alphabet");
            }
        }
    }
}

/*import java.util.Scanner;

public class alphabet {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            String str = sc.next();

            if (str.matches("[a-zA-Z]+")) {
                System.out.println("Alphabet");
            }
            else {
                System.out.println("Not Alphabet");
            }
        }
    }
}
*/
