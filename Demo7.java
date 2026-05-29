import java.util.LinkedList;
import java.util.Collection;
import java.util.Collections;
public class Demo7{
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        Collections.reverse(list);
        System.out.println(list);
    }
}
