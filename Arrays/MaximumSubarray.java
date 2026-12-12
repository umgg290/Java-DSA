import java.util.*;

public class MaximumSubarray {
    public static int solve(int[] a) {
        int best=a[0], sum=a[0];
        for(int i=1;i<a.length;i++) {
            sum=Math.max(a[i],sum+a[i]);
            best=Math.max(best,sum);
        }
        return best;
    }
}
