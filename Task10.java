import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the String");
        String str=sc.next();
        int maxLength=0;

        for (int i = 0; i < str.length(); i++) {
            String sub = "";

            for (int j = i; j < str.length(); j++) {
                if (sub.indexOf(str.charAt(j)) != -1) {
                    break;
                }
                sub += str.charAt(j);
            }

            if (sub.length() > maxLength) {
                maxLength = sub.length();
            }
        }

        System.out.println("Length of longest substring = " + maxLength);
    }
    
}
