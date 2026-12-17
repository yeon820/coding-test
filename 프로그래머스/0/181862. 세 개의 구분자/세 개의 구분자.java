import java.util.*;
class Solution {
    public String[] solution(String myStr) {
        myStr = myStr.replace("a", "c").replace("b", "c");
        String[] answer = myStr.split("c");
        
        ArrayList<String> arr = new ArrayList<>();
        
        for(String a : answer) {
            if(!a.isEmpty()) {
                arr.add(a);
            }
        }
        
        if(arr.size() == 0) {
            arr.add("EMPTY");
        }
        
        return arr.toArray(new String[0]);
    }
}