import java.util.*;
public class occur {
    public static int firstoccurance(int[] arr,int target){
        int low=0,high=arr.length-1,lowocc=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==target){
                lowocc=mid;
                high=mid-1;

            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return lowocc;
    }
    public static int lastoccurance(int[] arr,int target){
        int low=0,high=arr.length-1,lowocc=-1;
         while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==target){
                lowocc=mid;
                low=mid+1;

            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return lowocc;

    }
    public static void main(String[] args) {
        int[] arr={1,2,12,12,12,14,15};
        int target=12;
        int first=firstoccurance(arr, target);
        int last=lastoccurance(arr, target);
        if(first==-1){
            System.out.println("not found");
        }
        else{
            System.out.println("first occurance  "+first);
            System.out.println("last occurance  "+last);
        }
    }

    
}
