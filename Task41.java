import java.util.Scanner;

public class Task41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size");
        int size1 = sc.nextInt();

        int[] arr1 = new int[size1];

        System.out.println("Enter array elements");
        for (int i = 0; i < size1; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.println("Enter K");
        int k = sc.nextInt();

        int largest = Integer.MAX_VALUE;
        int kthLargest = 0;

        for (int i = 0; i < k; i++) {
            int max = Integer.MIN_VALUE;

            for (int j = 0; j < size1; j++) {
                if (arr1[j] < largest && arr1[j] > max) {
                    max = arr1[j];
                }
            }

            kthLargest = max;
            largest = max;
        }

        System.out.println("Kth Largest Element = " + kthLargest);
    }
}