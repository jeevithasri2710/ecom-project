public class arraysub {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        int k = 2;

        for (int i = 0; i <= arr.length - k; i++) {
            for (int j = i; j < i + k; j++) {
                System.out.print(arr[j] + " ");
            }
            System.out.println();
        }
    }
}

    

