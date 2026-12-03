import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

public class DirectorySizeCalculator {
    static class Entry {
        String name;
        long fileSize; // >= 0 means file; -1 means directory
        Entry[] children;

        private Entry(String name, long fileSize, Entry[] children) {
            this.name = name;
            this.fileSize = fileSize;
            this.children = children;
        }

        static Entry file(String name, long sizeKB) {
            return new Entry(name, sizeKB, new Entry[0]);
        }

        static Entry directory(String name, Entry... children) {
            return new Entry(name, -1, children);
        }

        boolean isFile() { return fileSize >= 0; }
    }

    public static long totalSize(Entry root) {
        Set<Entry> visited = Collections.newSetFromMap(new IdentityHashMap<>());
        return totalSize(root, visited);
    }

    private static long totalSize(Entry entry, Set<Entry> visited) {
        if (entry == null || !visited.add(entry)) return 0; // avoids cycles/shared entries
        if (entry.isFile()) return entry.fileSize;

        long total = 0;
        for (Entry child : entry.children) total += totalSize(child, visited);
        return total;
    }

    public static void main(String[] args) {
        Entry project = Entry.directory("project",
            Entry.directory("src",
                Entry.file("main.java", 100),
                Entry.file("utils.java", 50)),
            Entry.directory("docs",
                Entry.file("readme.txt", 10),
                Entry.directory("guides", Entry.file("setup.pdf", 200))),
            Entry.file("config.xml", 20));

        System.out.println(totalSize(project) + " KB"); // 380 KB
    }
}
