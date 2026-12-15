import java.util.Scanner;

public class Task60 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the arrays");
        int size=sc.nextInt();
        System.out.println("enter the array elements");
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
         int l=arr.length;
         for(int i=0;i<l;i++){
            for(int j=i;j<l;j++){
                int sum=0;
                for(int k=i;k<j;k++ ){
                sum=sum+arr[k];
                }
                 System.out.println(sum);
            }
         }
        
    }
}
