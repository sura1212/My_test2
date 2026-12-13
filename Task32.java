import java.util.Scanner;

public class Task32 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of array");
        int size=sc.nextInt();
        System.out.println("enter the array elements");
        int[] arr=new int[size];
        for(int i=0; i<size;i++){
            arr[i]=sc.nextInt();
        }
        int[] leftmax=new int[size];
        int[]  rightmax=new int[size];
        leftmax[0]=rightmax[0];
        for(int i=0; i<arr.length;i++){
            leftmax[i]=Math.max(leftmax[i-1], arr[i]);
        }
          rightmax[size - 1] = arr[size- 1];
        for (int i = size - 2; i >= 0; i--) {
            rightmax[i] = Math.max(rightmax[i + 1], arr[i]);
        }

        int water = 0;

        for (int i = 0; i < size; i++) {
            water += Math.min(leftmax[i], rightmax[i]) - arr[i];
        }
        System.out.println(water);
    }
    
}
