/*import java.util.Scanner;
public class odd_evenn {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        for(int i=0;i<num;i++){
            System.out.println("even");
            if (i%2==0){
                System.out.println(i+" ");
            }
        }
        for(int i=0;i<num;i++){
            System.out.println("odd");
            if(i%2!=0){
                System.out.println(i+" ");
            }
        }

    }
}
/*

import java.util.Scanner;

public class odd_evenn {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        String even = "";
        String odd = "";

        for (int i = 1; i <= num; i++) {

            if (i % 2 == 0) {
                even = even + i + " ";
            } else {
                odd = odd + i + " ";
            }
        }

        System.out.println("Even numbers: " + even);
        System.out.println("Odd numbers: " + odd);
    }
}
 */


import java.util.Scanner;

public class odd_evenn {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        String even = "";
        String odd = "";
        int evensum=0;
        int oddsum=0;

        for (int i = 1; i <= num; i++) {

            if (i % 2 == 0) {
                even = even + i + " ";
                evensum=evensum+i;
            } else {
                odd = odd + i + " ";
                oddsum=oddsum+i;

            }
        }

        System.out.println("Even numbers: " + evensum);
        System.out.println("Odd numbers: " + oddsum);
    }
} 