import java.util.*;
import java.util.stream.*;
class Solution {
    public int solution(int[] array) {
        int answer = 0;
        for(int i = 0; i < array.length; i++) {
            int[] arr = Stream.of(String.valueOf(array[i]).split(""))
                        .mapToInt(Integer::parseInt).toArray();
            for(int j = 0; j < arr.length; j++) {
                if (arr[j] == 7) {
                    answer++;
                }
            }
        }
        return answer;
    }
}