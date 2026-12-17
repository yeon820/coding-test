import java.util.*;
import java.util.stream.*;
class Solution {
    public int[] solution(int[] num_list, int n) {
        int[] answer = {};
        List<Integer> list = Arrays.stream(num_list).boxed().collect(Collectors.toList());
        List<Integer> arr = new ArrayList<>();
        
        for(int i = 0; i < list.size(); i = i + n) {
            arr.add(list.get(i));
        }
        
        
        return arr.stream().mapToInt(Integer::intValue).toArray();
    }
}