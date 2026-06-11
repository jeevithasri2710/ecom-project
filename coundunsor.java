public class coundunsor {
    public static void main(String[] args) {
        int[] arr = {12, 7, 9, 21, 7, 15}; 
        int target = 7; 
        int count =0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target){
                count++;
                found=true;
            }
        }
        if(found==true){
            System.out.println("The key is"+" "+target+" "+"found at the times of"+" "+count);
        }
        else{
            System.out.println("The key not count");
        }
            
    }
    
}
