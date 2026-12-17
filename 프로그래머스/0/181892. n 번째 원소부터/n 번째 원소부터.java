import java.util.*;
import java.util.stream.*;
class Solution {
    public int[] solution(int[] num_list, int n) {
        List<Integer> list = Arrays.stream(num_list).boxed().collect(Collectors.toList());
        list = new ArrayList<>(list.subList(n-1, num_list.length));
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}