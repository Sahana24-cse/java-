package array;

import java.util.Scanner;

public class find_duplicate {
        public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();
        int arr[] = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < size; i++) {

            boolean duplicate = false;

            for (int j = i + 1; j < size; j++) {

                if (arr[i] == arr[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate == true) {
                System.out.println(arr[i]);
            }

        }
    }
}
/* 
package array;

import java.util.Scanner;

public class find_duplicate {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int arr[]=new int[size];
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();			
		}
		for(int i=0;i<size;i++) {
			int count=0;
			for(int j=i+1;j<size;j++) {
				if(arr[i]==arr[j]) {
					count++;
					break;
				}
			}
			if(count==1) {
				System.out.println(arr[i]);
			}
		}
		sc.close();
	}

}
*/
