class Solution {
    public int solution(int n) {
        int answer = 0;
        for(int i = n; i >= 3; i--) {
            int hap = 1;
            for(int j = i; j >= 2; j--) {
                if( i % j == 0) {
                    hap++;
                }
                if(hap >= 3) {
                    answer++;
                    break;
                }
            }
        }
        return answer;
    }
}