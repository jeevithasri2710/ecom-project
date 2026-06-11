public public class Example {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int complement = target - num;
            System.out.println("num = " + num + ", complement = " + complement);
        }
    }
    
