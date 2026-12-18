import java.util.*;
class Solution {
    public int solution(int[] array) {
        int maxCount = 0;
        int maxKey = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < array.length; i++) {
            map.put(array[i], map.getOrDefault(array[i],  0) + 1);
        }
        boolean gubun = false;
        for(Map.Entry<Integer, Integer> e : map.entrySet()) {
            if(e.getValue() > maxCount) {
                maxCount = e.getValue();
                maxKey = e.getKey();
                gubun = false;
            } else if(e.getValue() == maxCount ) {
                gubun = true;
            }
        }
        
        
        
        return gubun ? -1 : maxKey;
    }
}