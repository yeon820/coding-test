class Solution {
    public String solution(String my_string, String overwrite_string, int s) {
        String answer = "";
        String[] my_arr = my_string.split("");
        String[] overwrite_arr = overwrite_string.split("");
        int j = 0;
        for(int i = s; j < overwrite_string.length(); i++) {
            my_arr[i] = overwrite_arr[j];
            j++;
        }
        answer = String.join("", my_arr);
        return answer;
    }
}