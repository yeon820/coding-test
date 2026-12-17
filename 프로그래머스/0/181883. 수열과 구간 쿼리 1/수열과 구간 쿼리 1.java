import java.util.*;
class Solution {
    public int[] solution(int[] arr, int[][] queries) {
        int[] answer = Arrays.copyOf(arr,arr.length);
        for(int j = 0; j < queries.length; j++) {
            int s = queries[j][0];
            int e = queries[j][1];
            for(int i = 0; i < arr.length; i++){
                if(s <= i && i <= e) {
                    answer[i] = answer[i] + 1;
                }
            }            
        }
        return answer;
    }
}