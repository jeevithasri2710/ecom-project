public public class vs1 {
    public static int stairs(int[] arr, int n) {
        if (n <= 1) {
            return 1; 
        }
        if (arr[n] != -1) {
            return arr[n];
        }
       
        arr[n] = stairs(arr, n - 1) + stairs(arr, n - 2);
        return arr[n];
    }

    public static void main(String[] args) {
        int n = 5;
        int[] arr = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            arr[i] = -1;
        }
        int value = stairs(arr, n);
        System.out.println("Number of ways to climb " + n + " steps: " + value);
    }
}/*
1+1+1+1+1
1+1+1+2
1+1+2+1
1+2+1+1
2+1+1+1
1+2+2
2+1+2
2+2+1
*/

 
