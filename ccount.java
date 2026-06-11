import java.util.ArrayList;

public class ccount {

    public static int listcount(ArrayList<Integer> list, int target, int index) {
        if (index >= list.size()) {
            return 0;
        }
        int count = 0;
        if (list.get(index) == target) {
            count = 1;
        }
        return count + listcount(list, target, index + 1);
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(4);
        list.add(1);
        list.add(2);
        list.add(1);
        list.add(3);

        int target = 1;
        int result = listcount(list, target, 0);

        System.out.println(result);
    }
}