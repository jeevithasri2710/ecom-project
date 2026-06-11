import java.util.ArrayList;

public class palindreom {

    public static void reverse(ArrayList<Character> list, int start, int end) {
        if (start >= end) {
            return;
        }
        char temp = list.get(start);
        list.set(start, list.get(end));
        list.set(end, temp);

        reverse(list, start + 1, end - 1);
    }

    public static void main(String[] args) {
        ArrayList<Character> list = new ArrayList<>();

        list.add('m');
        list.add('a');
        list.add('d');
        list.add('a');
        list.add('m');

        System.out.println("Original List: " + list);
        reverse(list, 0, list.size() - 1);
        System.out.println("Reversed List: " + list);
    }
}
