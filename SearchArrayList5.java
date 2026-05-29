import java.util.ArrayList;

public class SearchArrayList5 {
    public static void main(String[] args) {
        
        ArrayList<String> list = new ArrayList<>();

        list.add("Apple");
        list.add("Banana");
        list.add("Mango");

        System.out.println(list.contains("Banana"));
    }    
}
