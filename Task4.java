import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
        System.out.println("enter the num");
        int num1=sc.nextInt();
        int num2=num1;
        int reves=0;
        while (num1>0) {
            int re=num1%10;
            reves=reves+(re*re*re);
            num1=num1/10;
            
        }
        if(num2==reves){
            System.out.println("Armstrong Number");
        }
        else{
            System.out.println("not Armstrong Number");
        }
    }
    
}
