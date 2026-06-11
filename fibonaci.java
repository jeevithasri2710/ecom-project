public class fibonaci {
    public static void fib(String[] args) {

        if(n==0){
            return 0;
        }
        else if(n==1){
            return 1;
        }
        else{
            return fib(n-1)+fib(n-2);
        }
    }
    public static void main(String[] args) {
        int n=5;
        int result=fib(n);
        System.out.println(result);
        
    }
    
}
