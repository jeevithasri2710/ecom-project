public class cou {
    public static void main(String[] args) {
        int arr[]={0,1,2,3};
        int key[]={0,1,2};
        int p=arr[0]^arr[1]^arr[2]^arr[3];
        int n=key[0]^key[1]^key[2];
        int l=p^n;
        System.out.println(l);


        
    }
    
}
