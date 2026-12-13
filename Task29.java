import java.util.Scanner;

public class Task29 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of co");
        int co=sc.nextInt();
        System.out.println("enter the size of rows");
        int row=sc.nextInt();
        int[][] arr=new int[co][row];
        for(int i=0; i<co; i++){
            for(int j=0; j<row;j++){
                arr[i][j]=sc.nextInt();
            }
        }
                int top = 0;
        int bottom = arr.length - 1;

        int left = 0;
        int right = arr[0].length - 1;

        System.out.println("Spiral Matrix:");

        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                System.out.print(arr[top][i] + " ");
            }
            top++;
        }


    }
    
}
