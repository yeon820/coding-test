import java.util.*;
class Solution {
    public int solution(String num_str) {
        int answer = 0;
        for(int num : num_str.toCharArray()) {
            answer = answer + num - '0';
        }
        return answer;
    }
}