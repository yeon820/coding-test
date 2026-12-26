class Solution {
    public int solution(String my_string) {
        int answer = 0;
        String[] arr = my_string.split(" ");
        for(int i = 1; i < arr.length; i = i + 2) {
            int num1 = Integer.parseInt(arr[i - 1]);
            int num2 = Integer.parseInt(arr[i + 1]);
            if(i == 1) {
                if("+".equals(arr[i])) {
                    answer = num1 + num2;
                } else {
                    answer= num1 - num2;
                }
            } else {
                if("+".equals(arr[i])) {
                    answer += num2;
                } else {
                    answer -= num2;
                }
            }
            
        }
        return answer;
    }
}