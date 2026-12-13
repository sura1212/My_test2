import java.util.Scanner;

public class Tassk34 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the num");
        int num=sc.nextInt();
        int num1=num;
        int sum=0;
        int fe=1;
        while (num>0) {
            int re=num%10;
            for(int i=1;i<re;i++){
             fe=fe*i;
            }
            sum=sum+fe;
            num=num/10;
           
            
        }
        if(num1==sum){
            System.out.println("the is Strong Number");
        }
        else{
            System.out.println("the is not Strong Number");
        }
        
    }
 }

