import java.util.Arrays;
import java.util.Scanner;

public class Task22 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the of col");
        int co=sc.nextInt();
        System.out.println("enter the of row");
        int row=sc.nextInt();
        int[][] arr=new int[co][row];
        int[][] arr1=new int[co][row];
        System.out.println("array1");
        for(int i=0; i<co;i++){
            for(int j=0;j<row;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("array2");
         for(int i=0; i<co;i++){
            for(int j=0;j<row;j++){
                arr1[i][j]=sc.nextInt();
            }
        }
        int[][] result=new int[co][row];
        System.out.println(" the Matrix Multiplication");
        for(int i=0;i<co;i++){
            for(int j=0;j<row;j++){
                result[i][j]=arr[i][j]*arr1[i][j];
            }
        }
        System.out.println(Arrays.toString(result));
    }
    
}
