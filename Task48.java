import java.util.Scanner;

public class Task48 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        System.out.println("enter the arrays eleme");
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int one=0;
        int zero=0;
        for(int i=0; i<arr.length-1;i++){
            if(arr[i]==0){
                one++;
            }
            else if (arr[i]==0) {
                zero++;
                
            } else {
                System.out.println("no count");
            }

        }
        System.out.println("one="+one);
        System.out.println("zero="+zero);
    }
    
}
