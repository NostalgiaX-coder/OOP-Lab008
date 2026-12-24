import java.util.Comparator;

public class ShortlexComparator
        implements Comparator<String> {

    @Override
    public int compare(String s1, String s2) {

        int result = Integer.compare(
                s1.length(), s2.length()
        );

        if (result != 0) {
            return result;
        }

        return s1.compareToIgnoreCase(s2);
    }
}