import java.util.LinkedList;
import java.util.ListIterator;

public class ListIteratorDemo {
    public static void main(String args[]) {
        LinkedList list = new LinkedList();
        list.add("Ajay");
        list.add("Mohan");
        list.add("Ganesh");
        list.add("Dinesh");
        System.out.println(list);
        ListIterator ltr = list.listIterator();
        while (ltr.hasNext()) {
            String s = (String) ltr.next();
            if (s.equals("Mohan"))
                ltr.remove();
            else if (s.equals("Naresh"))
                ltr.add("Sugar");
            else if (s.equals("Prashant"))
                ltr.set("Manoj");
        }
        System.out.println(list);
    }
}