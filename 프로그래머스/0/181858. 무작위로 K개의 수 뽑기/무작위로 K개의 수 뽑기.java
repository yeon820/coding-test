import java.util.*;
class Solution {
    public int[] solution(int[] arr, int k) {
        ArrayList<Integer> list = new ArrayList<>(k);
        ArrayList<Integer> aList = new ArrayList<>();
        int[] answer = {};
        for(int i = 0; i < arr.length; i++) {
            if(!list.contains(arr[i])){
                list.add(arr[i]);
            }
        }
        
        for(int i = 0; i < k; i++) {
            if(i < list.size()) {
                aList.add(list.get(i));
            } else {
                aList.add(-1);
            }
        }
        
        return aList.stream().mapToInt(Integer::intValue).toArray();
    }
}