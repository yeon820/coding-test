import java.util.Arrays;
class Solution {
    public int[] solution(int[] num_list) {
        int[] newArray = Arrays.copyOf(num_list, num_list.length + 1);
        int l = num_list.length;
        
       if(num_list[l-1] > num_list[l-2]) {
            newArray[l] = num_list[l-1] - num_list[l-2];
        } else {
            newArray[l] = num_list[l-1] * 2;
        }
        return  newArray ;
    }
}