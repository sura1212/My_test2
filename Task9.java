import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of array");
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter target");
        int target=sc.nextInt();
        for(int i=0; i<arr.length-1;i++){
            for(int j=1;j<arr.length-2; j++){
                if(arr[i]+arr[j]== target){
                    System.out.print(arr[i]);
                    System.out.print(arr[j]);
                    System.out.print(target);
                }
            }
        }
    }
    
}
