import java.util.*;

public class TwoSum {
    public static int[] solve(int[] a, int k) {
        Map<Integer,Integer> m=new HashMap<>();
        for(int i=0;i<a.length;i++) {
            if(m.containsKey(k-a[i])) return new int[] {
                m.get(k-a[i]),i
            }
            ;
            m.put(a[i],i);
        }
        return new int[0];
    }
}
