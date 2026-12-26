import java.util.*;
class Solution {
    public String solution(String s) {
        String answer = "";
        Map<String, Integer> map = new HashMap<>();
        for(int i = 0; i < s.length(); i++) {
            String str = String.valueOf(s.charAt(i));
            map.put(str, map.getOrDefault(str, 0) + 1);   
            
        }
        TreeMap<String, Integer> sorted = new TreeMap<>(map);
        for(Map.Entry<String, Integer> e : sorted.entrySet()) {
            if(e.getValue() == 1) {
                answer += e.getKey();
            }
        }
        
        
        return answer;
    }
}