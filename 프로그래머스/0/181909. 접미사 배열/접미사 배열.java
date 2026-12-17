import java.util.*;
class Solution {
    public String[] solution(String my_string) {
        ArrayList<String> list = new ArrayList<String>();
        
        list.add(my_string);
        
        for(int i = 0; i < my_string.length() -1; i++) {
            list.add(my_string.substring(i+1));
        }
        
        Collections.sort(list);
        
        String[] answer = list.stream().toArray(String[]::new);
        
        return answer;
    }
}