package array;

import java.util.Scanner;
public class secondlargest {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        int size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int largest=Integer.MIN_VALUE;
        int secondlargest=Integer.MIN_VALUE;
        for(int i=0;i<size;i++){
            if(arr[i]>largest){
                secondlargest=largest;
                largest=arr[i];
            }
            else if (arr[i]!=largest && arr[i]>secondlargest){
                secondlargest=arr[i];
            }

        }
        System.out.println(secondlargest);
    }
}
