import java.util.*;
class Solution {
    public int solution(int[] rank, boolean[] attendance) {
        int answer = 0;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for(int i = 0; i < rank.length; i++) {
            if(attendance[i]) {
                map.put(rank[i], i);
            }
        }
        
        int a = map.pollFirstEntry().getValue();
        int b = map.pollFirstEntry().getValue();
        int c = map.pollFirstEntry().getValue();
        
        answer = 10000 * a + 100 * b + c;
        return answer;
    }
}