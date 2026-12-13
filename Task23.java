import java.util.Arrays;
import java.util.Scanner;

public class Task23 {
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
        int[][] transpose = new int[co][row];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < co; j++) {

                transpose[j][i] = arr[i][j];

            }
        }
        System.out.println(Arrays.toString(transpose));
    }
}
