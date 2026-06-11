public class subarray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        int k = 2;
        int max=0;

        for (int i = 0; i <= arr.length - k; i++) {
            int current =0;
            for (int j = i; j < i + k; j++) {
                System.out.print(arr[j] + " ");
                current+=arr[j];
            }
            System.out.println();
            if(current>max){
                max=current;

                
            }
            
        }
        System.out.println(max);
    }
}
