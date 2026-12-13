import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int low =sc.nextInt();
        int hight=sc.nextInt();
        for(int i=low;i<hight;i=i+2){
            System.out.println(i);
        }
    }
    
}
