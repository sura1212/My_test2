import java.util.Arrays;
import java.util.Scanner;

public class Task16 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        System.out.println("enter the array elements");
        int[ ] arr=new int[size];
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter size 2");
        int size2=sc.nextInt();
        System.out.println("enter the array elem 2");
        int[] arr2=new int[size2];
        for(int i=0;  i<size2;i++){
            arr[i]=sc.nextInt();
        }
        int[] result=new int[size+size2];
         int i = 0, j = 0, k = 0;
         while (i<size && j<size2) {
            if(arr[i]<arr2[j]){
                result[k++]=arr[i++];
            }
            else{
                result[k++]=arr2[i++];
            }
            
         }
         while (i < size) {
            result[k++] = arr[i++];
        }
         while (j< size2) {
            result[k++] = arr2[i++];
        }
        System.out.println(Arrays.toString(result));




    }
    
}
