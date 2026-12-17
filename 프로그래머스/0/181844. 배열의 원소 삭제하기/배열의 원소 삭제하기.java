import java.util.*;
import java.util.stream.*;
class Solution {
    public int[] solution(int[] arr, int[] delete_list) {
        int[] answer = {};
        List<Integer> lst = Arrays.stream(arr).boxed().collect(Collectors.toList());
        for(int i = 0; i < delete_list.length; i++) {
            if(lst.contains(delete_list[i])) {
                lst.remove(Integer.valueOf(delete_list[i]));
            }
        }
        return lst.stream().mapToInt(Integer::intValue).toArray();
    }
}