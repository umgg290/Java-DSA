import java.util.*;

public class SubarrayDivisibleByK {
    public static int solve(int[] a,int k) {
        Map<Integer,Integer> m=new HashMap<>();
        m.put(0,1);
        int rem=0,count=0;
        for(int x:a) {
            rem=(int)Math.floorMod((long)rem+x,(long)k);
            count+=m.getOrDefault(rem,0);
            m.merge(rem,1,Integer::sum);
        }
        return count;
    }
}
