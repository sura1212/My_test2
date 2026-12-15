import java.util.Arrays;
import java.util.Scanner;

public class Task58 {
    public static void main(String[] args) {
        
    
      Scanner sc=new Scanner(System.in);
        System.out.println("enter the arrays");
        int size=sc.nextInt();
        System.out.println("enter the array elements");
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
       System.out.println(Arrays.toString(arr));
        int count=0;
        int l=arr.length;
        for(int i=0;i<l;i++){
            for(int j=i;j<l;j++){
                
                   count =count+1;
                
                
            }
        }
        System.out.println("count="+count);
    }
    
}
    

