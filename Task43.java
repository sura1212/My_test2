import java.util.Scanner;

public class Task43 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int original = num;

        int squ = num * num;
        int sum = 0;

        while (squ > 0) {
            int rem = squ % 10;
            sum = sum + rem;
            squ = squ / 10;
        }

        if (sum == original) {
            System.out.println("Number is a Neon Number");
        } else {
            System.out.println("Number is not a Neon Number");
        }
    }
}