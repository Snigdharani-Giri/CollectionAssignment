import java.util.ArrayDeque;

public class DequqAsQueue19 {
    public static void main(String[] args) {
        ArrayDeque<Integer> queue = new ArrayDeque<>();

        queue.add(10);
        queue.add(30);
        queue.add(20);

        System.out.println(queue.poll());
        System.out.println(queue);
    }
}
