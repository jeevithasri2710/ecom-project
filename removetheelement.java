

public class removetheelement {
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 3, 4, 3, 5};
        int elementToRemove = 3;
    
        

        System.out.println("Array after removing " + elementToRemove + ":");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static int removeElement(int[] arr, int element) {
        int j = 0; 
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != element) {
                arr[j] = arr[i];
                j++;
            }
        }
        return j;
    }
}

    

