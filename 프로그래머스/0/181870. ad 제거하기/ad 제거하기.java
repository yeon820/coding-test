import java.util.*;
class Solution {
    public String[] solution(String[] strArr) {
        ArrayList<String> answer = new ArrayList<>(Arrays.asList(strArr));
        for(int i = 0; i < answer.size(); i++) {
            if(answer.get(i).contains("ad")) {
                answer.remove(i);
                i--;
            }
        }
        return answer.toArray(new String[answer.size()]);
    }
}