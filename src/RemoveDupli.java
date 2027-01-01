import java.util.LinkedHashSet;

public class RemoveDupli {
    public static void main(String args[]) {

        String s = "Written answer is in wrong letter format";

        char ch[] = s.toCharArray();
        LinkedHashSet<Character> h = new LinkedHashSet<>();
        for (int i = 0; i < s.length(); i++) {
            h.add(ch[i]);
        }
        String res = "";
        for (char c : h) {
            res = res + c;
        }
        System.out.println(res);
    }
}