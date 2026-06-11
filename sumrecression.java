import java.util.*;
public class sumrecression {
    public static int sum(ArrayList<Integer>list){
        if(list.isEmpty()){
            return 0;   }
            int currentlist=list.remove(0);
            return currentlist+sum(list);
        }
        public static void main(String[] args) {
            ArrayList<Integer> num=new ArrayList<>();
            num.add(5);
            num.add(6);
            num.add(7);
            int total=sum(num);
            System.out.println(total);
        }
    }
    