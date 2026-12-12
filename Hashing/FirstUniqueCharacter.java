import java.util.*;

public class FirstUniqueCharacter {
    public static int solve(String s) {
        Map<Character,Integer> m=new HashMap<>();
        for(char c:s.toCharArray())m.merge(c,1,Integer::sum);
        for(int i=0;i<s.length();i++)if(m.get(s.charAt(i))==1)return i;
        return -1;
    }
}
