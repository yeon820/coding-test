class Solution {
    public int solution(String s) {
        int answer = 0;
        String[] arr = s.split(" ");
        int lastNum = 0;
        for(int i = 0; i < arr.length; i++) {
            if(!"Z".equals(arr[i])) {
                answer += Integer.parseInt(arr[i]);
                lastNum = Integer.parseInt(arr[i]);
            } else {
                answer -= lastNum;
            }
        }
        return answer;
    }
}