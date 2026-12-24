import java.util.*;

public class Lab08 {

    public static void main(String[] args) {

        Set<Integer> a = new MySet<>();
        a.add(1);
        a.add(2);
        a.add(3);

        Set<Integer> b = new HashSet<>();
        b.add(3);
        b.add(2);
        b.add(1);

        System.out.println("=== Test equals ===");
        System.out.println(a.equals(b));
        System.out.println(b.equals(a));
        System.out.println(a == b);

        System.out.println("=== Test hashCode ===");
        System.out.println(a.hashCode());
        System.out.println(b.hashCode());
        System.out.println(a.hashCode() == b.hashCode());

        System.out.println("=== Test toArray ===");

        Object[] arr1 = a.toArray();
        Integer[] arr2 = a.toArray(new Integer[0]);

        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));

        System.out.println("=== Shortlex Comparator ===");

        List<String> words = new ArrayList<>();
        words.add("world");
        words.add("Hi");
        words.add("apple");
        words.add("A");
        words.add("cat");

        Collections.sort(words, new ShortlexComparator());

        System.out.println(words);

        Set<String> s1 = new MySet<>();
        s1.add("z");
        s1.add("apple");

        Set<String> s2 = new MySet<>();
        s2.add("aa");
        s2.add("bb");

        Set<String> s3 = new MySet<>();
        s3.add("one");

        List<Set<String>> sets = new ArrayList<>();
        sets.add(s1);
        sets.add(s2);
        sets.add(s3);

        System.out.println("=== Natural Ordering ===");

        Collections.sort(
                sets,
                SetComparator.setComparator(
                        Comparator.<String>naturalOrder()
                )
        );

        for (Set<String> set : sets) {
            System.out.println(Arrays.toString(set.toArray()));
        }

        System.out.println("=== Shortlex Ordering ===");

        Collections.sort(
                sets,
                SetComparator.setComparator(
                        new ShortlexComparator()
                )
        );

        for (Set<String> set : sets) {
            System.out.println(Arrays.toString(set.toArray()));
        }
    }
}