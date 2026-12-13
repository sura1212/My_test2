import java.util.Scanner;

public class Task26 {
    public static void main(String[] args) {
        Scanner sc=new  Scanner(System.in);
        System.out.println("enter the num");
        int num=sc.nextInt();
        String binary = Integer.toBinaryString(num);
        System.out.println(binary);
    }
    
}
