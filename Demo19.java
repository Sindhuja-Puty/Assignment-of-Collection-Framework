import java.util.ArrayDeque;
public class Demo19{
    public static void main(String[] args) {
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println(queue);
        System.out.println("Removed: "+queue.poll());
    }
}
