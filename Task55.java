public class Task55 {
    public static void main(String[] args) {
        int[] arr={5,-3,5};
        int leng=arr.length;
        
        int cur = arr[0], best = arr[0];
        int cur1=arr[0],best1=arr[0];
        for(int k=0;k<arr.length-1;k++){
           cur = Math.min(arr[k], cur + arr[k]);   
            best = Math.min(best, cur);
            cur1=Math.max(k, best1*arr[k]);
            best1=Math.max(best1,cur1);

        }
        System.out.println(best);
        System.out.println(best1);

    }
    
}
