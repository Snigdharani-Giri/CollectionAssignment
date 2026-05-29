import java.util.Stack;
import java.util.ArrayDeque;

public class CompareStackDeque20 {
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        
        s.push(10);
        s.push(20);

        ArrayDeque<Integer> d = new ArrayDeque<>();
        d.push(10);
        d.push(20);

        System.out.println("Stack Pop: "+s.pop());
        System.out.println("Deque Pop: "+d.pop());
    }
}
