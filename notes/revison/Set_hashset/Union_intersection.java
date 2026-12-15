import java.util.HashSet;
import java.util.Set;

public class Union_intersection {
    public static void main(String[] args) {
        Set<Integer> set1 = new HashSet<>(Set.of(1, 2, 3, 4));
        Set<Integer> set2 = new HashSet<>(Set.of(3, 4, 5, 6));

        Set<Integer> intersection = new HashSet<>(set1);
        Set<Integer> union = new HashSet<>(set1);

        intersection.addAll(set2);
        union.retainAll(set2);
        System.out.println(" union of both sets are "+ intersection );
        System.out.println(" intersection of both sets are "+ union);
    }
}
