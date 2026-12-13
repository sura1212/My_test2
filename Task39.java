import java.util.Arrays;
import java.util.Scanner;

public class Task39 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String str = sc.nextLine();
        char[] c=str.toCharArray();
        Arrays.sort(c);
        System.out.println(c);
    }
    
}
