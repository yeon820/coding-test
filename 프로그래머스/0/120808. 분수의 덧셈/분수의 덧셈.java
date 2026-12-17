import java.util.*;
class Solution {
    public int[] solution(int numer1, int denom1, int numer2, int denom2) {
        int[] answer = new int[2];
        int mo1 = denom1;
        int mo2 = denom2;
        if(mo1 % mo2 == 0) {
            numer2 *= (mo1 / mo2);
            denom2 *= (mo1 / mo2);
        } else if(mo2 % mo1 == 0) {
            numer1 *= (mo2 / mo1);
            denom1 *= (mo2 / mo1);
        }else if(mo1 != mo2) {
            numer1 *= mo2;
            denom1 *= mo2;
            numer2 *= mo1;
            denom2 *= mo1;
        }
        
        answer[0] = numer1 + numer2;
        answer[1] = denom1;
        
        List<Integer> arr1 = new ArrayList<>();
        List<Integer> arr2 = new ArrayList<>();
        
        for(int i = 1; i <= answer[0]; i++) {
            if(answer[0] % i == 0) {
                arr1.add(i);
            }
        }
        
        for(int i = 1; i <= answer[1]; i++) {
            if(answer[1] % i == 0) {
                arr2.add(i);
            }
        }
        
        for(int i = 0; i < arr1.size(); i++) {
            if(!arr2.contains(arr1.get(i))) {
                arr1.remove(i);
                i--;
            }
        }
        if(!(arr1.get(0) == 1 && arr1.size() == 1)) {
            answer[0] /= arr1.get(arr1.size() - 1);
            answer[1] /= arr1.get(arr1.size() - 1);
        }
        
        return answer;
    }
}