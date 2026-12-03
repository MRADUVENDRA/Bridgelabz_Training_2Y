public class StringPermutations {
    public static void generate(String s) {
        char[] a = s.toCharArray();
        permute(a, 0);
    }

    private static void permute(char[] a, int index) {
        if (index == a.length) {
            System.out.println(new String(a));
            return;
        }

        for (int i = index; i < a.length; i++) {
            swap(a, index, i);
            permute(a, index + 1);
            swap(a, index, i); // undo choice
        }
    }

    private static void swap(char[] a, int i, int j) {
        char t = a[i]; a[i] = a[j]; a[j] = t;
    }

    public static void main(String[] args) {
        generate("ABC");
    }
}
