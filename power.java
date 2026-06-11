import java.util.Scanner;
public class power {
    public static void main(String[] args){
        Scanner sc= new Scnner(System.in);
        int base=sc.nextInt();
        int exp=sc.nextInt();
        int pow=1;
    for(int i=1;i<=exp;i++){
        pow*=base;
        
    }
    }
    System.out.println("The power is"pow);
    
}
