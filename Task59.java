import java.util.Scanner;

public class Task59 {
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
                System.out.println("[ start="+i+""+"end="+j+""+"]");
                for(int k=i;k<j;k++ ){
                    System.out.print(arr[k]+" ");
                }
                System.out.println();
            }
        }
    }
    
}
