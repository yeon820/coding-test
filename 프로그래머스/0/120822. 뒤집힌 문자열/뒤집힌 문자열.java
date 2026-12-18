class Solution {
    public String solution(String my_string) {
        String answer = "";
        StringBuilder answerString = new StringBuilder();
        String[] arr = new String[my_string.length()];
        for(int i = my_string.length() - 1; i >= 0; i--) {
            answerString.append(my_string.charAt(i));
        }
        return answerString.toString();
    }
}