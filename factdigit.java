
/* //1. Print digits in reverse order 
	(1234 → 4 3 2 1)


import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        while (num > 0) {
            int rem = num % 10;
            System.out.print(rem + " ");
            num = num / 10;
        }
    }
}
*/
//2. Count number of digits 
	//(4567 → 4)

/*import java.util.Scanner;

public class count {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int count=0;

        while (num > 0) {
            count++;
            num = num / 10;
        }
        System.out.println(count);
    }
}

 */

//3. Sum of all digits 
	//(234 → 9)
/* 
import java.util.Scanner;
    public class sumdigit{
        public static void main(String[]args){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int sum=0;
            while(n>0){
                int rem=n%10;
                sum=sum+rem;
                n=n/10;
            }
            System.out.println(+sum);
        }

}

*/

//4. Product of all digits 
	//(123 → 6)
/* 
import java.util.Scanner;
    public class productdigit{
        public static void main(String[]args){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int product=1;
            while(n>0){
                int rem=n%10;
                product=product*rem;
                n=n/10;
            }
            System.out.println(+product);
        }

}
*/
//5. Sum of factorial of each digit 
	//(145 → 145) | 
/* 
import java.util.Scanner;
    public class factdigit{
        public static void main(String[]args){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int sum=0;
            while(n>0){
                int rem=n%10;
                int fact=1;
                for(int i=1;i<=rem;i++){
                    fact=fact*i;
                }
                sum=sum+fact;
                n=n/10;
            }
            System.out.println(sum);
        }

}
*/