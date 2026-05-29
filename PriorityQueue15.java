import java.util.PriorityQueue;

public class PriorityQueue15 {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(30);
        pq.add(10);
        pq.add(20);

        System.out.println(pq);

        pq.remove();

        System.out.println(pq);
    }
}
