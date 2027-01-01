import java.util.TreeSet;

public class SortArrTree {
    public static void main(String[] args){
        TreeSet ts = new TreeSet();
        int arr[]= {45,23,12,14,56};

        for (int i = 0;i<arr.length;i++){
            ts.add(arr[i]);
        }
        System.out.println(ts);

    }
}
