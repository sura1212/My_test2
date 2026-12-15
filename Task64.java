import java.util.Scanner;

public class Task64 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the arrays");
        int size=sc.nextInt();
        System.out.println("enter the array elements");
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int n=arr.length;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum=sum+arr[j];
                if(sum%2==0){
                    for(int k=i;k<j;k++){
                        System.out.print(arr[k]+ "");
                    }
                }
                System.out.println();
            }
        }
    }
}
