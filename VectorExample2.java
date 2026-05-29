import java.util.Vector;

public class VectorExample2 {
    public static void main(String[] args) {
        
        Vector<String> v = new Vector<>();

        v.add("Java");
        v.add("Python");
        v.add("Java");
        v.add(null);

        System.out.println(v);
    }
}
