import java.util.*;

public class UniqueOccurrences {
    public static boolean solve(int[] a) {
        Map<Integer,Integer> m=new HashMap<>();
        for(int x:a)m.merge(x,1,Integer::sum);
        return new HashSet<>(m.values()).size()==m.size();
    }
}
