import java.util.TreeSet;

public class TreeSet14 {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();

        set.add(10);
        set.add(50);
        set.add(20);

        System.out.println(set.descendingSet());
    }
}
