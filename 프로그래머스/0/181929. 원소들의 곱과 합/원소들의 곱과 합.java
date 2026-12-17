class Solution {
    public int solution(int[] num_list) {
        int val1 = 1;
        int val2 = 0;
        
        for(int a : num_list) {
            val1 *= a;
        }
        
        for(int b : num_list) {
            val2 += b;
        }
        System.out.println(val1 + " " + val2 * val2);
        
        return val1 <= (val2 * val2) ? 1 : 0;
    }
}