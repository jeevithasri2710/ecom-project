import java.util.Scanner;
public class pow {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the base");
    int base=sc.nextInt();
    System.out.println("Enter exp");
    int exp=sc.nextInt();
    int result=1;
    while(exp>0){
        if(exp%2==1){
            result*=base;
            exp--;
            
        }
        else{
            
            base*=base;
            exp/=2;
        }
    }
    System.out.println(result);
    sc.close();
}
}f