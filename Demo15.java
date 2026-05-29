import java.util.PriorityQueue;
public class Demo15{
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(30);
        pq.add(10);
        pq.add(20);
        System.out.println("Queue: "+pq);
        pq.remove();
        System.out.println("After Removal: "+pq);
    }
}
