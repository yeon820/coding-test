class Solution {
    public String solution(String rsp) {
        String answer = "";
        for(char c : rsp.toCharArray()) {
            if(String.valueOf(c).equals("2")) {
                answer += "0";
            } else if(String.valueOf(c).equals("0")) {
                answer += "5";
            } else {
                answer += "2";
            }
        }
        return answer;
    }
}