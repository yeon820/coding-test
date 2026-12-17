class Solution {
    public String solution(String[] my_strings, int[][] parts) {
        String answer = "";
        for(int i = 0; i < parts.length; i++) {
            int s = parts[i][0];
            int e = parts[i][1];
            String my_string = my_strings[i];
            answer += my_string.substring(s, e + 1);
            
        }
        return answer;
    }
}