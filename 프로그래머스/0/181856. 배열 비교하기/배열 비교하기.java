class Solution {
    public int solution(int[] arr1, int[] arr2) {
        int answer = 0;
        int length1 = arr1.length;
        int length2 = arr2.length;
        int sum1 = 0;
        int sum2 = 0;
        for(int a : arr1) {
                sum1 += a;
        }
        for(int b : arr2) {
            sum2 += b;
        }
        
        if(length1 != length2) {
            answer = length1 > length2 ? 1 : -1;
        } else if(length1 == length2) {
            answer = sum1 > sum2 ? 1 : -1;
            if(sum1 == sum2) {
                answer = 0;
            }
            
        }
        return answer;
    }
}