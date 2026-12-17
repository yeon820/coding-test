class Solution {
    public int[][] solution(int n) {
        int[][] answer = new int[n][n];
        for(int i = 0; i < answer.length; i++) {
            for(int j = 0; j < answer[i].length; j++) {
                int num = 0;
                if(i == j) {
                    num = 1;
                }
                answer[i][j] = num;
            }
        }
        return answer;
    }
}