import java.util.*;
class Solution {
    public String solution(String my_string, int m, int c) {
        String answer = "";
        ArrayList<ArrayList<Character>> list = new ArrayList<>();
        
        for(int i = 0; i < my_string.length(); i += m) {
            ArrayList<Character> row = new ArrayList<>();
            for(int j = i; j < i + m && j < my_string.length(); j++) {
                row.add(my_string.charAt(j));
            }
            list.add(row);
        }
        
        
        StringBuilder sb = new StringBuilder();
        for(ArrayList<Character> row : list) {
            if(c - 1 < row.size() ) {
                sb.append(row.get(c-1));                
            }
        }
        
        return sb.toString();
    }
}