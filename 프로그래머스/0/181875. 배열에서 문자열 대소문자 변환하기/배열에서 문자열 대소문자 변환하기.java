import java.util.*;
class Solution {
    public String[] solution(String[] strArr) {
        String[] answer = {};
        ArrayList<String> arr = new ArrayList<>(Arrays.asList(strArr));
        for(int i = 0; i < arr.size(); i++) {
            arr.set(i, i % 2 == 1 ? (arr.get(i)).toUpperCase() : (arr.get(i)).toLowerCase());
        }
        return arr.toArray(new String[arr.size()]);
    }
}