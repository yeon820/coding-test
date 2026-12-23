class Solution {
    public int solution(int n) {
        int answer = 1;
        int num = n;
        for(int i = 2; i <= n+1; i++) {
            if(num / i == 0) {
                answer = i - 1;
                break;
            } else {
                num /= i;
            }     
        }
        return answer;
    }
}