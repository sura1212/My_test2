import java.util.Scanner;

public class Task24 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string");
        String text=sc.next();
         int count = 1;
         StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {

           
            if (i + 1 < text.length() &&
            text.charAt(i) ==text.charAt(i + 1)) {

                count++;

            } else {

                
                result.append(text.charAt(i));
                result.append(count);

                count = 1;
            }
        }
    }
    
}
