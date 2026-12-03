import java.util.ArrayList;
import java.util.List;

public class SubsetSum {
    // Prints one subset whose sum is target; returns whether one exists.
    public static boolean findOne(int[] a, int target) {
        return search(a, 0, target, new ArrayList<>());
    }

    private static boolean search(int[] a, int index, int remaining, List<Integer> chosen) {
        if (remaining == 0) {
            System.out.println(chosen);
            return true;
        }
        if (index == a.length) return false;

        chosen.add(a[index]); // include
        if (search(a, index + 1, remaining - a[index], chosen)) return true;
        chosen.remove(chosen.size() - 1); // undo

        return search(a, index + 1, remaining, chosen); // exclude
    }

    public static void main(String[] args) {
        int[] a = {3, 34, 4, 12, 5, 2};
        System.out.println("Found: " + findOne(a, 9));
    }
}
