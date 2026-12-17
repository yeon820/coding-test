class Solution {
    public int solution(int slice, int n) {
        int answer = n / slice;
        int num = n % slice;
        if(num > 0) {
            answer += 1;
        }
        return answer;
    }
}