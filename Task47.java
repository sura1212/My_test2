import java.util.Arrays;
import java.util.Scanner;

public class Task47 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int n=sc.nextInt();
        System.out.println("enter the elem");
        int[] arr=new int[n];
        for(int i=0; i<n;i++){
            arr[i]=sc.nextInt();
        }
        int[] freq = new int[n];

        for (int i = 0; i < n; i++) {
            freq[i] = 1;

            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    freq[i]++;
                    freq[j] = -1;
                }
            }
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {

                if (freq[i] > freq[j] ||
                   (freq[i] == freq[j] && arr[i] > arr[j])) {

                    int temp = freq[i];
                    freq[i] = freq[j];
                    freq[j] = temp;

                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(freq));
    }
    
}
