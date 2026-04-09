import java.util.*;

public class SetExample {
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();
        hs.add(3); hs.add(1); hs.add(2);

        TreeSet<Integer> ts = new TreeSet<>(hs);

        System.out.println("HashSet: " + hs);
        System.out.println("TreeSet: " + ts);
    }
}