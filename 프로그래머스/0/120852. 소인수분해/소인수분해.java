import java.util.*;
class Solution {
    public int[] solution(int n) {
        List<Integer> arr = new ArrayList<>();
        int num = n;
        for(int i = 2; i <= n; i++) {
            if(num % i == 0) {
                arr.add(i);
                while(num % i == 0) {
                    num /= i;
                }
            }
        }
        return arr.stream().mapToInt(x -> x).toArray();
    }
}