class Solution {
    public int solution(int n) {
        int answer = 2;
        int i = 0;
        while (i != n) {
            if(Math.pow(i, 2) == n) {
                answer = 1;
                break;
            } else {
                i++;
            }
        }
        return answer;
    }
}