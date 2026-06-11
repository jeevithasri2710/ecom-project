import java.util.Scanner;
public class maindiagnal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size");
        int size=sc.nextInt();
        int[][] matrix=new int[size][size];
        System.out.println("Enter the first matrix");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        System.out.println("The matrix is");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        int sum=0;

        for(int i=0;i<size;i++){
            sum+=matrix[i][i];
        }
        
        System.out.println("The sum of the main diagonal element is"+" "+sum);
        sc.close();
    }   
    
}
