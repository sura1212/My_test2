import java.util.Scanner;

public class Task17 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        System.out.println("enter the array elements");
        int[ ] arr=new int[size];
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter the target");
        int target=sc.nextInt();
        for(int i=0; i<arr.length-1; i++){
            for(int  j=1; j<arr.length-2; j++){
                if(arr[i]+arr[j]== target){
                    System.out.println(i + ""+j);
                }
            }
        }
    }    
}
