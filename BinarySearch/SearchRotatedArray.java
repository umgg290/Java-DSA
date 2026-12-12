import java.util.*;

public class SearchRotatedArray {
    public static int solve(int[] a,int k) {
        int l=0,r=a.length-1;
        while(l<=r) {
            int m=l+(r-l)/2;
            if(a[m]==k)return m;
            if(a[l]<=a[m]) {
                if(a[l]<=k && k<a[m])r=m-1;
                else l=m+1;
            }
            else {
                if(a[m]<k && k<=a[r])l=m+1;
                else r=m-1;
            }
        }
        return -1;
    }
}
