import java.util.Arrays;
class Solution {
    public int[] solution(int[] arr, int[][] queries) {
        for(int i = 0; i < queries.length; i++) {
            int s = queries[i][0];
            int e = queries[i][1];
            int k = queries[i][2];
            
            for(int j = s; j <= e; j++) {
                if(j != 0 && j % k == 0) {
                    arr[j]++;
                } else if (j == 0) {
                    arr[j]++;
                }
            }
        }
        return arr;
    }
}