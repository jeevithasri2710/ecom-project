import java.util.Scanner;
public class primebt {
    public static  main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number ");
        int num=sc.nextInt();
        if(num<=1){
            return false;
             }

        else{
            for(int i=0;i<Math.sqrt(num);i++){
                if(num%i==0){
                    return false;
                }
            }
            return true;
    
        }
        sc.close();
    }
}