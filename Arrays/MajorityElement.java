import java.util.*;

public class MajorityElement {
    public static int solve(int[] a) {
        int c=0,v=0;
        for(int x:a) {
            if(c==0)v=x;
            c+=x==v?1:-1;
        }
        return v;
    }
}
