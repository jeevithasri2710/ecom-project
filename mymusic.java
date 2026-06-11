import java.util.Scanner;
public class mymusic {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter you choice");
        int choice=sc.nextInt();
        if(choice==1){
            System.out.println("Enter the name of the song");
            String song=sc.nextLine();

        }
        sc.close();
    }
}
