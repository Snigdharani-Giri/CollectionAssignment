import java.util.PriorityQueue;

public class PriorityQueueSorting16 {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(40);
        pq.add(10);
        pq.add(30);
        pq.add(50);

        while(!pq.isEmpty()){
            System.out.println(pq.poll());
        }
    }
}
