import java.util.Scanner;

public class Task35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size");
        int size = sc.nextInt();

        System.out.println("Enter array elements");
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        int maxnum = arr[0];
        int minnum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maxnum) {
                maxnum = arr[i];
            }

            if (arr[i] < minnum) {
                minnum = arr[i];
            }
        }

        System.out.println("Max Number = " + maxnum);
        System.out.println("Min Number = " + minnum);
    }
}