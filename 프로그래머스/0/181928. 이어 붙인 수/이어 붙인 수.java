class Solution {
    public int solution(int[] num_list) {
        int answer = 0;
        String even = ""; // 짝수
        String odd = ""; // 홀수
        for(int a : num_list) {
            if(a % 2 == 1) {
                odd += ("" + a);
            } else {
                even += ("" + a);
            }
        }
        System.out.println(odd + " " + even);
        return Integer.parseInt(odd) + Integer.parseInt(even);
    }
}