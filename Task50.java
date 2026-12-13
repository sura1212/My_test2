
import java.util.Scanner;

public class Task50 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter the array:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        int maxpro = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] * arr[j] > maxpro) {
                    maxpro = arr[i] * arr[j];
                }
            }
        }

        System.out.println("Maximum Product: " + maxpro);
    }
}
