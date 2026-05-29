import java.util.HashSet;
import java.util.LinkedHashSet;

public class CompareSets12 {
    public static void main(String[] args) {
        
        HashSet<String>  hs = new HashSet<>();
        hs.add("B");
        hs.add("A");
        hs.add("C");

        LinkedHashSet<String> s = new LinkedHashSet<>();
        s.add("B");
        s.add("A");
        s.add("C");

        System.out.println("HashSet: "+hs);
        System.out.println("LinkedHashSet: "+s);
    }
}
