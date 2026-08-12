import java.util.*;
class Solution {
    public long solution(long n) {
        String s = Long.toString(n);
        
        String[] str = s.split("");
        
        Arrays.sort(str,Collections.reverseOrder());
        
        StringBuilder sb = new StringBuilder();
        
        for(int i=0; i<str.length;i++){
            sb.append(str[i]);}
        
    
    
       long answer = Long.parseLong(sb.toString());
        
        return answer;
    }
}