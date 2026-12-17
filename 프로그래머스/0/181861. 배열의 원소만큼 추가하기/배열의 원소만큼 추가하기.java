import java.util.*;
class Solution {
    public int[] solution(int[] arr) {
        int[] answer = {};
        ArrayList<Integer> x = new ArrayList<>();
        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr[i]; j++) {
                x.add(arr[i]);
            }
        }
        return x.stream().mapToInt(Integer::intValue).toArray();
    }
}