import java.util.*;

public class KokoEatingBananas {
    public static int solve(int[] a,int h) {
        int l=1,r=0;
        for(int x:a)r=Math.max(r,x);
        while(l<r) {
            int m=l+(r-l)/2;
            long hours=0;
            for(int x:a)hours+=(x+(long)m-1)/m;
            if(hours<=h)r=m;
            else l=m+1;
        }
        return l;
    }
}
