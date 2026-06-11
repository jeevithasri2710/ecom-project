import java.util.Arrays;

public class factrevpow {

    public static int factorial(int n) {
        if (n == 0) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void reverseArray(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
        reverseArray(arr, start + 1, end - 1);
    }

    public static int power(int base, int exponent) {
        if (exponent == 0) {
            return 1;
        }
        return base * power(base, exponent - 1);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int base = 2;
        int exponent = 3;
        int n = 5;

        int result1 = factorial(n);
        reverseArray(arr, 0, arr.length - 1);
        int result3 = power(base, exponent);

        System.out.println("Factorial of " + n + " = " + result1);
        System.out.println("Reversed array = " + Arrays.toString(arr));
        System.out.println(base + "^" + exponent + " = " + result3);
    }
}
