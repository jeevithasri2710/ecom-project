import java.util.Scanner;
public class factor {
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value");
        int fact=sc.nextInt();
        for(int i=1;i<fact-1;i++){
            if(fact%i==0){
                System.out.println("PRint the groups "+ i);
            }

        }
        sc.close();

    }

}

