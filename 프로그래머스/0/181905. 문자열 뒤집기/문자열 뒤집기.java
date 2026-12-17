import java.util.*;
class Solution {
    public String solution(String my_string, int s, int e) {
        String answer = "";
        String str = new StringBuilder(my_string.substring(s, e + 1)).reverse().toString();
        answer = answer.concat(my_string.replace(my_string.substring(s, e + 1), str));
        
        
        return answer;
    }
}