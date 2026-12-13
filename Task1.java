import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the num");
        int num=sc.nextInt();
        int reves=0;
        while (num>0) {
            int re=num%10;
            reves=reves*10+re;
            num=num/10;
            
        }
        System.out.println(reves);
    }
    
}
