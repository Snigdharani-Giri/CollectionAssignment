import java.util.EnumSet;

enum Days{
    MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY,SUNDAY
}
public class EnumSet11 {
    public static void main(String[] args) {
        EnumSet<Days> days = EnumSet.allOf(Days.class);

        System.out.println(days);
    }
}
