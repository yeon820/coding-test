class Solution {
    public int[][] solution(int n) {
        int[][] answer = new int[n][n];
        int top = 0, right = n - 1, bottom = n - 1, left = 0;
        int num = 1;
        
        while(num <= n * n) {
            for(int j = left; j <= right; j++) {
                answer[top][j] = num++;
            }            
            top++;
            
            for(int i = top; i <= bottom; i++) {
                answer[i][right] = num++;
            }
            
            right--;
            
            for(int j = right; j >= left; j--) {
                answer[bottom][j] = num++;
            }
            
            bottom--;
            
            for(int i = bottom; i >= top; i--) {
                answer[i][left] = num++;
            }
            
            left++;
        }
        return answer;
    }
}