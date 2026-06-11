import java.util.ArrayList;

public class occurance {

    public static void removeElement(ArrayList<Integer> list, int target, int index) {
        if (index >= list.size()) {
            return;
        }

        if (list.get(index) == target) {
            list.remove(index);
            removeElement(list, target, index); 
        } else {
            removeElement(list, target, index + 1);
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(4);
        list.add(1);
        list.add(2);
        list.add(1);
        list.add(3);

        int target = 1;
        System.out.println("Original List: " + list);
        removeElement(list, target, 0);
        System.out.println("List after removing " + target + ": " + list);
    }
}