import java.util.ArrayList;
import java.util.List;
public class ContainsOrNot {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Banana");
        list.add("Pinapple");
        list.add("Orange");
        list.add("Mango");
        System.out.println("Contains Mango or not ? :" +list.contains("Mango"));
        System.out.println("Contains Strawberry Or Not? :" +list.contains("Strawberry"));
        }
}