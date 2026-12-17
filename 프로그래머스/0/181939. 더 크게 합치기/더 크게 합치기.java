class Solution {
    public int solution(int a, int b) {
        int val1 = Integer.parseInt(String.valueOf(a) + b);
        int val2 = Integer.parseInt(String.valueOf(b) + a); 
        
        return val1 >= val2 ? val1 : val2;
    }
}