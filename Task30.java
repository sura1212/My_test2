import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class Task30 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size string array");
        int size=sc.nextInt();
        String[] arr=new String[size];
        for(int i=0;i<size; i++){
            arr[i]=sc.next();
        }
         HashMap<String, ArrayList<String>> map = new HashMap<>();
        for (String word : arr) {
            char[] ch = word.toCharArray();
            Arrays.sort(ch);
            String key = new String(ch);
            map.putIfAbsent(key, new ArrayList<>());

            map.get(key).add(word);
        }

        System.out.println(map.values());
    }
    
}
