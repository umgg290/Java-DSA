import java.util.*;

public class BinarySearch {
    public static int solve(int[] a,int k) {
        int l=0,r=a.length-1;
        while(l<=r) {
            int m=l+(r-l)/2;
            if(a[m]==k)return m;
            if(a[m]<k)l=m+1;
            else r=m-1;
        }
        return -1;
    }
}
