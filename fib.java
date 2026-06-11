public class fib {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        fib[0]=0;
        fib[1]=1;    for(int i=2;i<=num;i++){
            fib[i]=fib[0]+fib[1];

        }
        System.out.println(fib[i]);
    }
}
