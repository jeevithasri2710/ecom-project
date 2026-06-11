import java.util.Scanner;
public class poweroftwo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of n");
        int n=sc.nextInt();
        int count=0;
        while(n>1){
            n>>=1;
            count++;
        }
        System.out.println("The position of the only bit:"+count);
        sc.close();
    }
    
}
