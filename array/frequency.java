package array;
import java.util.Scanner;
public class Frequency {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int arr []=new int[size];

        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        for(int i=0;i<size;i++){
            boolean visited=false;

            for(int k=0;k<i;k++){
                if(arr[i]==arr[k]){
                    visited=true;
                    break;
                }
            }
            if(visited=false){
                int count=0;
                for(int j=0;j<size;j++){
                    if(arr[i]==arr[j]){
                        count++;
                    }
                }
                System.out.print(arr[i]+"-"+count);
            }
        }

    }
}
