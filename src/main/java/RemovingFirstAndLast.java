import java.util.LinkedList;
import java.util.List;
public class RemovingFirstAndLast {
    public static void main(String[] args) {
        List<Integer> list = new LinkedList<>();
        list.add(300);
        list.add(400);
        list.add(500);
        list.add(600);
        list.add(700);
        list.add(800);
        System.out.println("Removing First Element:" +list.removeFirst());
        System.out.println("Removing Last Element: "+list.removeLast());
        System.out.println("After removing the ArrayList:"+list);
        }
}