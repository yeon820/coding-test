class Solution {
    public String solution(String code) {
        String answer = "";
        String[] arr = code.split("");
        int mode = 0;
        for (int i = 0; i < arr.length; i ++) {
            if(mode == 0) {
                if(!arr[i].equals("1")) {
                    if(i % 2 == 0) {
                        answer = answer.concat(arr[i]);  
                    }                  
                } else {
                     mode = arr[i].equals("1") ? 1 : 0;                      
                }
               
            } else if(mode == 1){
                if(!arr[i].equals("1")) {
                    if(i % 2 == 1) {
                        answer = answer.concat(arr[i]);  
                    }                  
                } else {
                     mode = arr[i].equals("1") ? 0 : 1;                      
                }
            }
        }
        return answer.equals("") ? "EMPTY" : answer;
    }
}