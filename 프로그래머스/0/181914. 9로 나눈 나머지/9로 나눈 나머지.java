class Solution {
    public int solution(String number) {
        int answer = 0;
        for(int i = 0; i < number.length(); i++) {
            int num = number.charAt(i);
            answer += num - '0';
        }
        return answer % 9;
    }
}