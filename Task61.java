import java.util.Scanner;

public class Task61 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the arrays");
        int size=sc.nextInt();
        System.out.println("enter the array elements");
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int max=arr[0];
        int curmax=arr[0];
        for(int i=1;i<arr.length;i++){
            curmax=Math.max(curmax, arr[i]+curmax);
            max=Math.max(max, curmax);
        }
        System.out.println("max="+max);
    }
    
}
