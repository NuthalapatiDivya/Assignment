import java.util.ArrayList;
import java.util.List;
public class diffdwsizeisEmpty {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);
        System.out.println("Size of the ArrayList: "+list.size());
        if(list.isEmpty()){
            System.out.println("Empty List!!!");
        }
        else{
            System.out.println("Elements in the list: "+list);
        }
        list.clear();
        System.out.println(list);
        System.out.println("Size of the List:" +list.size());
        System.out.println("List is Empty or Not:" +list.isEmpty());
        }
}
