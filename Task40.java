import java.util.Arrays;
import java.util.Scanner;

public class Task40 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size1");
        int size1=sc.nextInt();
        System.out.println("enter the size2");
        int size2=sc.nextInt();
        System.out.println("enter the arr1");
        int[] arr1=new int[size1];
        for(int i=0; i<size1;i++){
            arr1[i]=sc.nextInt();

        }
        int[] arr2=new int[size2];
        for(int i=0; i<size2;i++){
            arr2[i]=sc.nextInt();

        }
        int[] temp=new int[size1];
        int k=0;
        for(int i=0; i<arr1.length||i<arr2.length;i++){
            if(arr1[i]==arr2[i]){
                temp[k]=arr1[i];
                k++;

            }
        }
        System.out.println(Arrays.toString(temp));


    }
}
