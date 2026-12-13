import java.util.Scanner;
 
public class Task49 {
 
    public static double findMedian(int[] arr1, int[] arr2) {
 
        int m = arr1.length;
        int n = arr2.length;
 
        int[] merge = new int[m + n];
 
        int i = 0, j = 0, k = 0;
 
        while (i < m && j < n) {
            if (arr1[i] < arr2[j]) {
                merge[k++] = arr1[i++];
            } else {
                merge[k++] = arr2[j++];
            }
        }
 
        while (i < m) {
            merge[k++] = arr1[i++];
        }
 
        while (j < n) {
            merge[k++] = arr2[j++];
        }
 
        int len = merge.length;
 
        if (len % 2 == 0) {
            return (merge[len / 2 - 1] + merge[len / 2]) / 2.0;
        } else {
            return merge[len / 2];
        }
    }
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter size of first array:");
        int n1 = sc.nextInt();
 
        int[] arr1 = new int[n1];
 
        System.out.println("Enter first sorted array elements:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }
 
        System.out.println("Enter size of second array:");
        int n2 = sc.nextInt();
 
        int[] arr2 = new int[n2];
 
        System.out.println("Enter second sorted array elements:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }
 
        System.out.println("Median = " + findMedian(arr1, arr2));
    }
}
