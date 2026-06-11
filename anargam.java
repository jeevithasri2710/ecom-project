import java.util.Scanner;
import java.util.Arrays;
public class anargam {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first string");
        String sentance=sc.nextLine();
        System.out.println("Enter the second string");
        String sentance1=sc.nextLine();
        sentance=sentance.replace("\\s","").toLowerCase();
        sentance1=sentance1.replace("\\s","").toLowerCase();
        char[] arr1=sentance.toCharArray();
        char[] arr2=sentance1.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        if(Arrays.equals(arr1,arr2)){
            System.out.println("The strings are anargam");
        }
        else{
            System.out.println("The strings are not anargam");
    
        }
        sc.close();
    }
}
    