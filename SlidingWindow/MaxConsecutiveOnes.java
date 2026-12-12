import java.util.*;

public class MaxConsecutiveOnes {
    public static int solve(int[] a,int k) {
        int l=0,z=0,best=0;
        for(int r=0;r<a.length;r++) {
            if(a[r]==0)z++;
            while(z>k) {
                if(a[l++]==0)z--;
            }
            best=Math.max(best,r-l+1);
        }
        return best;
    }
}
