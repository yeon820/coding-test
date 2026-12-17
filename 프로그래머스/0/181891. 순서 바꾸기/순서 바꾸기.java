import java.util.*;
import java.util.stream.*;
class Solution {
    public int[] solution(int[] num_list, int n) {
        List<Integer> list = Arrays.stream(num_list).boxed().collect(Collectors.toList());
        List<Integer> subList = list.subList(n, list.size());
        List<Integer> fList = list.subList(0, n);
        subList.addAll(fList);
        return subList.stream().mapToInt(Integer::intValue).toArray();
    }
}