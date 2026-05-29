import java.util.Vector;

public class RemoveEven6 {
    public static void main(String[] args) {
        Vector<Integer> v = new Vector<>();

        for(int i = 1; i<= 10; i++){
            v.add(i);
        }

        v.removeIf(num -> num % 2 == 0);

        System.out.println(v);
    }
}
