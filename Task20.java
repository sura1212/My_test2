import java.util.Scanner;

public class Task20 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the num");
        int num=sc.nextInt();
        int fist=0;
        int se=1;
        for(int i=0; i<num; i++){
            System.out.print(fist);
            int next=fist+se;
            fist=se;
            se=next;

        }
    }
    
}
