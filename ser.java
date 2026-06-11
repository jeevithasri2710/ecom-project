public class ser {
    public static void main(String[] args) {
        int n=5;
        int i=2;
        int m=1<<i;
        
        if((n&m)!=0)
        {
            System.out.println("The ith bit is one");
        }
        else{
            System.out.println("The ith bit is zero");
        }
    
        
    }
    
}
