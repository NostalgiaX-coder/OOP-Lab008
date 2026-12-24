import java.util.Set;

public class Lab07 {
    public static void main(String[] args) {
        Set<Integer> a = new MySet<>();
        Set<Integer> b = new MySet<>();

        System.out.println(a.isEmpty());
        System.out.println(a.add(1));
        System.out.println(a.add(2));
        System.out.println(a.add(3));
        System.out.println(a.add(2));
        System.out.println(a.size());
        System.out.println(a.contains(2));
        System.out.println(a.contains(4));
        System.out.println(a.contains("2"));
        System.out.println(a.remove(1));
        System.out.println(a.remove(1));

        b.add(3);
        b.add(4);

        System.out.println(a.containsAll(b));

        System.out.println(a.addAll(b));
        System.out.println(a.containsAll(b));
        System.out.println(a.size());
        System.out.println(a.contains(2));
        System.out.println(a.addAll(b));

        System.out.println(a.retainAll(b));
        System.out.println(a.size());
        System.out.println(a.containsAll(b));
        System.out.println(a.retainAll(b));

        a.add(2);
        System.out.println(a.removeAll(b));
        System.out.println(a.size());
        System.out.println(a.contains(2));
        System.out.println(a.removeAll(b));

        int sum = 0;
        for (Integer element : b) {
            sum += element;
        }
        System.out.println(sum);

        a.clear();
        System.out.println(a.isEmpty());
        System.out.println(a.size());

        Set<String> words = new MySet<>();
        words.add("hello");
        words.add("world");
        words.add("hello");

        System.out.println(words.size());
        System.out.println(words.contains("hello"));
        System.out.println(words.contains("world"));
    }
}