package array;

import java.util.Scanner;

public class linear_search {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int key = sc.nextInt();

        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                System.out.println("Element found");
                return;
            }  
        }
        System.out.println("Element not found");
    }
}

/*
//using bool or flag (initiallt bool=false or flag=0)

import java.util.Scanner;

public class linear_search {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int key = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < n; i++) {

            if (arr[i] == key) {
                found = true;
                break;
            }
        }

        if (found == true) {
            System.out.println("Element found");
        } else {
            System.out.println("Element not found");
        }
    }
}

//flag

int flag = 0;

for (int i = 0; i < n; i++) {
    if (arr[i] == key) {
        flag = 1;
        break;
    }
}

if (flag == 1) {
    System.out.println("Element found");
} else {
    System.out.println("Element not found");
}
*/