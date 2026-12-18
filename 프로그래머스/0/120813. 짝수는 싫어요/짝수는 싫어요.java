import java.util.*;
class Solution {
    public int[] solution(int n) {
        int[] answer = {};
        List<Integer> arr = new ArrayList<>();
        int i = 1;
        while (i <= n) {
            if(i % 2 == 1) {
                arr.add(i);
            }
            i++;
        }
        return arr.stream().mapToInt(Integer::intValue).toArray();
    }
}