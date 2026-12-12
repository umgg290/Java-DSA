import java.util.*;

public class ValidAnagram {
    public static boolean solve(String s,String t) {
        if(s.length()!=t.length())return false;
        char[] a=s.toCharArray(),b=t.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a,b);
    }
}
