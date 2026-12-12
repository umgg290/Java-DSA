import java.util.*;

public class ContainsDuplicate {
    public static boolean solve(int[] a) {
        Set<Integer> s=new HashSet<>();
        for(int x:a)if(!s.add(x))return true;
        return false;
    }
}
