import java.util.Stack;
import java.util.ArrayDeque;
public class Demo20{
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        System.out.println("Stack: "+stack);

        ArrayDeque<Integer> deque = new ArrayDeque<>();
        deque.push(10);
        deque.push(20);
        System.out.println("ArrayDeque: "+deque);
    }
}
