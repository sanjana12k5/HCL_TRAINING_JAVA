import java.util.LinkedList;

// 23 Nov 2026 - Design HashSet (LeetCode 705) using chaining

public class MyHashSet {

    private static final int BUCKETS = 1009;
    private final LinkedList<Integer>[] table;

    @SuppressWarnings("unchecked")
    public MyHashSet() {
        table = new LinkedList[BUCKETS];
        for (int i = 0; i < BUCKETS; i++) {
            table[i] = new LinkedList<>();
        }
    }

    private int hash(int key) {
        return key % BUCKETS;
    }

    public void add(int key) {
        LinkedList<Integer> bucket = table[hash(key)];
        if (!bucket.contains(key)) {
            bucket.add(key);
        }
    }

    public void remove(int key) {
        table[hash(key)].remove(Integer.valueOf(key));
    }

    public boolean contains(int key) {
        return table[hash(key)].contains(key);
    }

    public static void main(String[] args) {
        MyHashSet set = new MyHashSet();
        set.add(1);
        set.add(2);
        System.out.println(set.contains(1));    // true
        System.out.println(set.contains(3));    // false
        set.add(2);
        System.out.println(set.contains(2));    // true
        set.remove(2);
        System.out.println(set.contains(2));    // false
        set.add(1010);                          // same bucket as 1
        System.out.println(set.contains(1010)); // true
    }
}
