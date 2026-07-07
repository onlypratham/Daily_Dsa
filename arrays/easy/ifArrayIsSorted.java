import java.util.Scanner;

public class ifArrayIsSorted {

    public static void ifSorted(int[] arr, int n) {

        for (int idx = 0; idx < n - 1; idx++) {
            if (arr[idx] > arr[idx + 1]) {
                System.out.println("Not Sorted");
                return;
            }
        }

        System.out.println("Sorted");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Number of elements array should have");
        int n = sc.nextInt();

        sc.nextLine(); // consume newline

        System.out.println("Enter " + n + " elements:");
        String s = sc.nextLine();

        String[] arr = s.split(" ");

        int[] arrr = new int[n];

        for(int i = 0; i < n; i++) {
            arrr[i] = Integer.parseInt(arr[i]);
        }

        ifSorted(arrr, n);

        sc.close();
    }
}