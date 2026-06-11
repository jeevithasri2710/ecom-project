import java.util.HashMap;
import java.util.Scanner;

public class hash1 {
    public static void main(String[] args) {
        HashMap<String,String> capital=new HashMap<>();
        capital.put("Tamil Nadu","Chennai");
        capital.put("maharashtra","Mumbai");
        capital.put("Karnataka","Bengaluru");
        capital.put("kerala","Thiruvanthapuram");
        capital.put("Gujarat","Gandhinagar");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the name of the state");
        String state=sc.nextLine();
        if(capital.containsKey(state)){
            System.out.println("The capital of "+state+" is"+capital.get(state));

        }
        else{
            System.out.println("The state is not found");
        }
        sc.close();
    }
    
}
