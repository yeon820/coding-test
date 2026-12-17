import java.util.*;
class Solution {
    public List solution(String[] str_list) {
        List<String> list = Arrays.asList(str_list);
        int l = list.indexOf("l");
        int r = list.indexOf("r");
            System.out.println(l + " " + r);
        if(l == -1 && r == -1) {
            return new ArrayList<String>();            
        } else if (r == -1 || (l != -1 && l < r)) {
            return list.subList(0, l);
        } else {
            return list.subList(r + 1, list.size());
        }
    }
}