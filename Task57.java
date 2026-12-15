import java.util.Arrays;
import java.util.Scanner;

public class Task57 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the arrays");
        int size=sc.nextInt();
        System.out.println("enter the array elements");
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("the array element"+Arrays.toString(arr));
        int l=arr.length;
        for(int i=0;i<l;i++){
            for(int j=i;j<l;j++){
                for(int k=i;k<j;k++ ){
                    System.out.print(arr[k]+" ");
                }
                System.out.println();
            }
        }
    }
    
}
