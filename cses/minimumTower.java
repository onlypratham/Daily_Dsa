import java.util.ArrayList;
import java.util.Scanner;

public class minimumTower {

    public static int minimum_number_of_towers(int n, int[] cubes) {
        ArrayList<Integer> towers = new ArrayList<>();

        for (int cube : cubes) {
            int pos = upperBound(towers, cube);

            if (pos == towers.size()) {
                towers.add(cube);
            } else {
                towers.set(pos, cube);
            }
        }
        return towers.size();
    }

    // binary search: first element > target
    static int upperBound(ArrayList<Integer> list, int target) {
        int left = 0, right = list.size();

        while (left < right) {
            int mid = (left + right) / 2;

            if (list.get(mid) > target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] cubes = new int[n];

        for (int i = 0; i < n; i++) {
            cubes[i] = sc.nextInt();
        }

        int result = minimum_number_of_towers(n, cubes);
        System.out.println(result);
    }
}