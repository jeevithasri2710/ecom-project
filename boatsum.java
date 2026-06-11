import java.util.Arrays;
public class boatsum {


    public static int numRescueBoats(int[] people) {
        Arrays.sort(people);  
        int k=1;
        for(int i=1;i<arr.length.people;i++)
        while (left <= right) {
            if (people[left] + people[right] <= limit) {
               
                left++;
                right--;
            } else {
               
                right--;
            }
            boats++;
        }
        return boats;
    }

    public static void main(String[] args) {
        int[] people = {0,0,1,1,2,2,3,3,4,4};
       

        System.out.println("Minimum boats needed = " + numRescueBoats(people, limit));
    }
}

    
