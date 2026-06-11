public class rev {
    public static void main(String[] args) {
        int n=5;
        System.out.println("The value of the n is in bit"+" "+Integer.toBinaryString(n));
        int result=0;
        int bit=4;
        for(int i=0;i<bit;i++){
            result<<=1;
            result|=(n&1);
            n>>=1;

        }
        System.out.println(Integer.toBinaryString(result));
    }
    
}
