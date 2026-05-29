import java.util.ArrayDeque;

public class DequqAsStack18 {
    public static void main(String[] args) {
        ArrayDeque<Integer>stack = new ArrayDeque<>();

        stack.push(10);
        stack.push(30);
        stack.push(20);

        System.out.println(stack.pop());
        System.out.println(stack);
    }
}
