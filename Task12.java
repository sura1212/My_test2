import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc=new  Scanner(System.in);
        System.out.println("enter the num");
        int num=sc.nextInt();
        int sum=0;
        for(int i=1;i<num;i++){
            if(num%i==0){
                sum=sum+i;
            }

        }
        if(num==sum){
            System.out.println("Perfect Number");
        }
        else{
            System.out.println(" no Perfect Number");
        }
        
    }
    
}
