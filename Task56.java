public class Task56 {
    public static void main(String[] args) {
        int[] arr = {9,9, 0, 9};              
        int n = arr.length;

        boolean hasZero = false;
        for (int x : arr) if (x == 0) { hasZero = true; break; }
        if (!hasZero) {                     
            System.out.println(-1);
            return;
        }

        int best = 1;

        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) continue;

            int prod = 1;
            for (int step = 1; step < n; step++) {
                int idx = (i + step) % n;
                if (arr[idx] == 0) break;
                prod *= arr[idx];
                best = Math.max(best, prod);
            }

            prod = 1;
            for (int step = 1; step < n; step++) {
                int idx = (i - step + n) % n;
                if (arr[idx] == 0) break;
                prod *= arr[idx];
                best = Math.max(best, prod);
            }
        }

        System.out.println(best);           
    }
}