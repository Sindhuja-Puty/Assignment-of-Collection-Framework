import java.util.Stack;
public class Demo3{
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Stack: "+stack);
        System.out.println("Peek Element: "+stack.peek());
        System.out.println("Popped Element: "+stack.pop());
        System.out.println("Stack After pop: "+stack);
    }
}
