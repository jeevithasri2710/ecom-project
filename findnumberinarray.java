public class findnumberinarray {
    public static void main(String[] args) {
        int[] arr = {12, 5, 9, 21, 7, 15}; 
        int target = 21; 
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println("Number " + target + " found at index " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Number " + target + " not found in array.");
        }
    }
}
