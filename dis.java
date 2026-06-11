public class dis {
    public static int distinct(int[] arr){
        int low=0,high=arr.length-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==mid+1){
                low=mid+1;

            }
            else{
                high=mid-1;
            }
    }
    return low+1;
    
    }
    public static void main(String[] args) {
        int[] arr={1,2,3,5,6};
        int result=distinct(arr);
        System.out.println("The missing element is  "+result);
    }
}

