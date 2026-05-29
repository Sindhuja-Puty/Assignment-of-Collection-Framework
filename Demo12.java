import java.util.HashSet;
import java.util.LinkedHashSet;
public class Demo12{
    public static void main(String[] args) {
        HashSet<String> hs = new HashSet<>();
        hs.add("A");
        hs.add("C");
        hs.add("B");

        LinkedHashSet<String> lhs = new LinkedHashSet<>();
        lhs.add("A");
        lhs.add("C");
        lhs.add("B");

        System.out.println("HashSet: "+hs);
        System.out.println("LinkedHashSet: "+lhs);
    }
}
