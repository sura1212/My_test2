import java.util.Scanner;

public class Task62 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the arrays");
        int size=sc.nextInt();
        System.out.println("enter the array elements");
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int min=arr[0];
        int curmin=arr[0];
        for(int i=1;i<arr.length;i++){
            curmin=Math.min(curmin, arr[i]+curmin);
            min=Math.max(min, curmin);
        }
        System.out.println("max="+min);
    }
    
}
