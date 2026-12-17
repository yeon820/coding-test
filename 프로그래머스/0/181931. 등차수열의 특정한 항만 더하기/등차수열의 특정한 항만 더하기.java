class Solution {
    public int solution(int a, int d, boolean[] included) {
        int answer = 0;
        int val = 0;
        for(int i = 0; i < included.length; i++) {
            val = i == 0 ? a : val + d;
            if(included[i]) {
                answer += val;
            }
            
        }
        return answer;
    }
}