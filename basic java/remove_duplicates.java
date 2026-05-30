import java.util.*;

public class remove_duplicates {
    public static void remove_duplicates_from_sorted_array(int n, int[] array) {
        Set<Integer> unique_set = new LinkedHashSet<>(); // maintains order

        // Add elements
        for (int i = 0; i < n; i++) {
            unique_set.add(array[i]);
        }

        int index = 0;

        // Correct way to access Set
        for (int num : unique_set) {
            array[index] = num;
            index++;
        }

        System.out.println("New length: " + index);

        // Print updated array
        for (int i = 0; i < index; i++) {
            System.out.print(array[i] + " ");
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        remove_duplicates_from_sorted_array(n, array);
    }
}