import java.util.Scanner;

public class Task36 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.println("Enter size");
        int size = sc.nextInt();

        System.out.println("Enter array elements");
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        for(int i=0; i<arr.length;i++){
            for(int j=1;j<arr.length-1;j++){
                System.out.println(arr[i]+""+arr[j]);
            }
        }
    }
    
}
