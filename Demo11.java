import java.util.EnumSet;
enum Days{
    MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY,SUNDAY
}
public class Demo11{
    public static void main(String[] args) {
        EnumSet <Days> set = EnumSet.allOf(Days.class);
        System.out.println(set);
    }
}
