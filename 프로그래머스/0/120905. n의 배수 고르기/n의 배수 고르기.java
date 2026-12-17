import java.util.*;
import java.util.stream.*;
class Solution {
    public int[] solution(int n, int[] numlist) {
        List<Integer> answer = Arrays.stream(numlist).boxed().collect(Collectors.toList());
        for(int i = 0; i < answer.size(); i++) {
            if(answer.get(i) % n != 0) {
                answer.remove(i);
                i--;
            }
        }
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}