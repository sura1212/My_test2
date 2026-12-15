import java.util.Scanner;

public class Task63 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the arrays");
        int size=sc.nextInt();
        System.out.println("enter the array elements");
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int x=sc.nextInt();
        int n = arr.length;
        int minLen = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += arr[j];                 
                if (sum > x) {
                    int len = j - i + 1;
                    if (len < minLen) {
                        minLen = len;
                    }
                    break;                    
                }
            }
        }
    }
    
}
