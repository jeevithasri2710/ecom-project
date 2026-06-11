import java.util.Scanner;
public class prime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int num=sc.nextInt();
        if(num<=1){
            System.out.println("The number is never prime");
        }
        else{
            for(int  i=2;i<=num-1;i++){
                if(num%i!=0){
                    System.out.println("The prime number are"+i);
                                }
            }
            
        }
        sc.close();
     }
}