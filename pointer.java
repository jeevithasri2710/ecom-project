public class pointer {
    public static void main(String[] args) {
        int[] arr = {1, 3, 6, 9};
        int target = 4;
        int left = 0;
        int right = arr.length - 1;
        boolean found = false;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == target) {
                System.out.println("The target is found " );
                found = true;
                break;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        if (!found) {
            System.out.println("Target not found");
        }
    }
}
