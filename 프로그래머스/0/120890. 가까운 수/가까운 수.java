class Solution {
    public int solution(int[] array, int n) {
        int answer = 0;
        int num = 100;
        for(int i = 0; i < array.length; i++) {
            int min = Math.abs(array[i] - n);
            if(num > min) {
                num = min;
                System.out.println("a " + array[i] + " " + answer);
                answer = array[i];
            } else if(num == min) {
                answer = array[i] < answer ? array[i] : answer;
            }
        }
        return answer;
    }
}