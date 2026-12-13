import java.util.Scanner;

public class Task44 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        System.out.println("enter the elem");
        int[] arr=new int[size];
        for(int i=0; i<size;i++){
            arr[i]=sc.nextInt();
        }
        int positivet=0;
        int negative=0;
        int zero=0;
        for(int i=0; i<arr.length;i++){
            if(arr[i]>0){
                positivet++;
            }
            else if (arr[i]<0) {
                negative++;
                
            } else {
                zero++;
                
            }
        }
        System.out.println("positivet"+positivet);
        System.out.println("negative"+negative);
        System.out.println("zero="+zero);
    }
    
}
