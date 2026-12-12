import java.util.*;

public class BubbleSort {
    public static void solve(int[] a) {
        for(int i=0;i<a.length-1;i++) {
            boolean changed=false;
            for(int j=0;j<a.length-i-1;j++) {
                if(a[j]>a[j+1]) {
                    int t=a[j];
                    a[j]=a[j+1];
                    a[j+1]=t;
                    changed=true;
                }
            }
            if(!changed)break;
        }
    }
}
