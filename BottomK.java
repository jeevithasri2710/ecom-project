import java.util.PriorityQueue;
import java.util.Arrays;

public class BottomK {

    public static int[] findKSmallest(int[] nums, int k) {

        if (k <= 0) return new int[0];

        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>((a, b) -> b - a);

        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];

            if (maxHeap.size() < k) {
                maxHeap.offer(x);
            } else if (x < maxHeap.peek()) {
                maxHeap.poll();
                maxHeap.offer(x);
            }
        }

        int[] out = new int[maxHeap.size()];
        int idx = 0;

        for (int val : maxHeap) {
            out[idx++] = val;
        }

        Arrays.sort(out);
        return out;
    }

    public static void main(String[] args) {

        int[] nums = {5, 12, 3, 17, 1, 9, 21, 8};
        int k = 3;

        int[] result = findKSmallest(nums, k);

        for (int x : result) {
            System.out.print(x + " ");
        }
    }
}
