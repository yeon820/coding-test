import java.util.ArrayList;
class Solution {
    public int[] solution(int l, int r) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = l; i <= r; i++) {
            int num = i;
            boolean flag = true;
            while(num > 0) {
                int digit = num % 10;
                if(digit != 0 && digit != 5) {
                    flag = false;
                    break;
                }
                num /= 10;
            }
            
            if(flag) {
                arr.add(i);
            }
           
        }
         if(arr.size() == 0) {
                arr.add(-1);
            }
        
        int[] arr1 = new int[arr.size()];
        for (int i = 0 ; i < arr.size() ; i++) 
            arr1[i] = arr.get(i).intValue();
        return arr1;
    }
}