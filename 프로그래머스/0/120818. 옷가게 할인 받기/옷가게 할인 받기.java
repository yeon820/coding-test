class Solution {
    public int solution(int price) {
        int answer = 0;
        if(price >= 500000) {
            System.out.println("50 " + price);
            answer = price - (int)Math.round(price * 0.2);
        } else if(price >= 300000) {
            System.out.println("30 " + price);
            answer = price - (int)Math.round(price * 0.1);            
        } else if(price >= 100000) {
            answer = price - (int)Math.round(price * 0.05);
        } else {
            answer = price;
        }
        return answer;
    }
}