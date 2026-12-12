import java.util.*;

public class MissingNumber {
    public static int solve(int[] a) {
        int x=a.length;
        for(int i=0;i<a.length;i++) x^=i^a[i];
        return x;
    }
}
