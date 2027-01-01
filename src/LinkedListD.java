import java.util.LinkedList;

public class LinkedListD {
    public static void main(String args[]){
        LinkedList<String> l = new LinkedList<>();
        l.add("B");
        l.add("C");
        l.add("D");
        l.add("E");
        l.add("F");
        l.addLast("Z");
        l.addFirst("A");
        l.add(1,"A1");
        System.out.println("Original List Data:"+l);
        l.removeFirst();
        l.removeLast();
        System.out.println("After deletion first & last object :"+l);
        l.remove("E");
        l.remove(2);
        System.out.println("After deletion : "+l);

        l.set(2,"Raj");
        System.out.println("After set:"+l);

        System.out.println(l.isEmpty());
        l.clear();
        System.out.println(l.isEmpty());

    }
}



//lowest element highest priority and higest element also have highest priority
//priority is based on 2 things
