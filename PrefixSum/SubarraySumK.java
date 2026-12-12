import java.util.*;

public class SubarraySumK {
    public static int solve(int[] a,int k) {
        Map<Long,Integer> m=new HashMap<>();
        m.put(0L,1);
        long s=0;
        int count=0;
        for(int x:a) {
            s+=x;
            count+=m.getOrDefault(s-k,0);
            m.merge(s,1,Integer::sum);
        }
        return count;
    }
}
