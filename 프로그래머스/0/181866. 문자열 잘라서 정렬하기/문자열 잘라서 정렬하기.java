import java.util.*;
class Solution {
    public String[] solution(String myString) {
        String[] arr = myString.split("x");
        
        ArrayList<String> strArr = new ArrayList<>();
        
        for(String a : arr) {
            if(!a.isEmpty()) {
                strArr.add(a);
            }
        }
            
        String[] answer = strArr.toArray(new String[0]);
        Arrays.sort(answer);
        return answer;
    }
}