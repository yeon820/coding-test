import java.util.*;
class Solution {
    public String solution(String my_string, int num1, int num2) {
        String answer = "";
        String[] arr = my_string.split("");
        String str1 = "";
        for(int i = 0; i < arr.length; i++) {
            if(i == num1) {
                str1 = arr[i];
            } else if(i == num2) {
                arr[num1] = arr[i];
                arr[num2] = str1;
            }
            
        }
        return String.join("", arr);
    }
}