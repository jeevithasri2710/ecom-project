public class binary {
    public static void main(String[] args) {
        int[] arr = {1, 4, 5, 7, 8, 9}; 
        int target = 7; 
        int found = -1; 
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {   
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                found = mid; 
                break;        
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (found == -1) {
            System.out.println("The key is not found");
        } else {
            System.out.println("The key is found at the index of " + found);
        }
    }
}
