public class perm {
    static void genPer(char[] str, int left, int right) {
        if (left == right) {
            System.out.println(String.valueOf(str));
            return;
        }
        for (int i = left; i <= right; i++) {
            swap(str, left, i);
            genPer(str, left + 1, right);
            swap(str, left, i);
        }
    }

    static void swap(char[] str, int i, int j) {
        char temp = str[i];
        str[i] = str[j];
        str[j] = temp;
    }

    public static void main(String[] args) {
        String s = "ABC";
        char[] arr = s.toCharArray();
        genPer(arr, 0, arr.length - 1);
    }
}

    

