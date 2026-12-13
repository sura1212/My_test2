import java.util.Arrays;
import java.util.Scanner;

public class Task31 {
    public static void main(String[] args) {
        Scanner sc=new  Scanner(System.in);
        System.out.println("enter the size of array");
        int size=sc.nextInt();
        System.out.println("enter the array elements");
        int[] arr=new int[size];
        for(int i=0; i<size;i++){
            arr[i]=sc.nextInt();
        }
        int[] result=new int[size];
        for(int i=0;i<arr.length-1;i++){
            result[i] = -1;

            for (int j = i + 1; j < size-1; j++) {
                if (arr[j] > arr[i]) {
                    result[i] = arr[j];
                    break;
                 }   
             }
        }
        System.out.println(Arrays.toString(result));
    }
}
