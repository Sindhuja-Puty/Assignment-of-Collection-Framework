import java.util.ArrayDeque;
import java.util.Deque;
public class Demo17{
    public static void main(String[] args) {
        ArrayDeque<String> dq = new ArrayDeque<>();
        dq.addFirst("A");
        dq.addLast("B");
        dq.addFirst("C");
        System.out.println(dq);
    }
}
