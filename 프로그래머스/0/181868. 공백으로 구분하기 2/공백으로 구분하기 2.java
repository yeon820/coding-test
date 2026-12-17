import java.util.*;
class Solution {
    public String[] solution(String my_string) {
        String[] answer = {};
        answer = my_string.trim().split(" ");
        ArrayList<String> arr = new ArrayList<>(Arrays.asList(answer));
        for(int i = 0; i < arr.size(); i++) {
            if(arr.get(i).isEmpty()) {
                arr.remove(i);
                i--;
            }
        }
        
        return arr.toArray(new String[arr.size()]);
    }
}