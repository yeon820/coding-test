class Solution {
    public String solution(String myString, String pat) {
        int idx = myString.lastIndexOf(pat.charAt(pat.length() - 1));
        String answer = myString.substring(0, idx + 1);
        return answer;
    }
}