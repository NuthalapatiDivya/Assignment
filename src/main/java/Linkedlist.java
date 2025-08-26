import java.util.LinkedList;
import java.util.List;
public class Linkedlist {
    public static void main(String[] args) {
        List<String> list = new LinkedList<>();
        list.add("Apple");
        list.add("Mango");
        list.add("Grapes");
        list.add("Banana");
        list.add("PineApple");
        System.out.println("Retriving the third element:"+list.get(2));
       }
}
