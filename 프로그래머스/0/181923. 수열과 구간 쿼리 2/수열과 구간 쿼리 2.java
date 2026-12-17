import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] solution(int[] arr, int[][] queries) {
        int[] answer = new int[queries.length];
        for (int i = 0; i < queries.length; i++){
            int s = queries[i][0];
            int e = queries[i][1];
            int k = queries[i][2];
            int val1 = Integer.MAX_VALUE;
            
            for(int j=s; j<=e; j++) {
                
                if(val1 > arr[j] && arr[j] > k) {
                    val1 = arr[j];
                }
            }  
            if(val1 == Integer.MAX_VALUE) {
                answer[i] = -1;
            } else if(val1 != Integer.MAX_VALUE){
                answer[i] = val1;
            }
            
        }
        
        return answer;
    }
}