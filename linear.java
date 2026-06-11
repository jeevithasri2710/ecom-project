

public class linear {
    public static int linsearch(int[] arr,int key) {
        

    
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                return i;
    
            }

    }
    return -1;
}
public static void main(String[] args) {
    int key=7;
        int arr[]={1,3,4,7,8,9};
        int result=linsearch(arr, key);
        if(result==-1){
            System.out.println("The key not found");
        }
        else{
            System.out.println("Key found at the index of"+" "+result);
        }

}
}
