import java.util.Scanner;
public class odd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("Bineary of"+n +"="+Integer.toBinaryString(n));
        if((n & 1)==0){
            System.out.println(n+"is Even");

        }
        else{
            System.out.println(n+"is odd");
        }sc.close();
    }
    
}
