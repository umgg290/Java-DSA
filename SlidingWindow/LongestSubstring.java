import java.util.*;

public class LongestSubstring {
    public static int solve(String s) {
        Map<Character,Integer> m=new HashMap<>();
        int l=0,best=0;
        for(int r=0;r<s.length();r++) {
            char c=s.charAt(r);
            l=Math.max(l,m.getOrDefault(c,-1)+1);
            m.put(c,r);
            best=Math.max(best,r-l+1);
        }
        return best;
    }
}
