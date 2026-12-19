class Solution {
    public int solution(int n) {
        int answer = 0;
        int a = n;
        int b = 6;
        while(b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        answer = n / a;
        return answer;
        
    }
}