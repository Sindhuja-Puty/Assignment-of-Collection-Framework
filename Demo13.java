import java.util.ArrayList;
import java.util.HashSet;
public class Demo13{
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(10);
        HashSet<Integer> set = new HashSet<>();
        System.out.println(set);
    }
}
