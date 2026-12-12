import java.util.*;

public class FruitIntoBaskets {
    public static int solve(int[] a) {
        Map<Integer,Integer> m=new HashMap<>();
        int l=0,best=0;
        for(int r=0;r<a.length;r++) {
            m.merge(a[r],1,Integer::sum);
            while(m.size()>2) {
                int x=a[l++];
                m.put(x,m.get(x)-1);
                if(m.get(x)==0)m.remove(x);
            }
            best=Math.max(best,r-l+1);
        }
        return best;
    }
}
