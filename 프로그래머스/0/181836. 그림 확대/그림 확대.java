import java.util.*;
class Solution {
    public String[] solution(String[] picture, int k) {
        String[] answer = {};
        List<String> lst = new ArrayList<>();
        for(int i = 0; i < picture.length; i++) {
            for(int j = 0; j < k; j++) {
                String p = "";
                for(char a : picture[i].toCharArray()) {
                    p = p + ("" + a).repeat(k);
                }
                lst.add(p);
            }
        }
        return lst.toArray(new String[0]);
    }
}