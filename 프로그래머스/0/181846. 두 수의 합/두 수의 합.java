import java.math.BigInteger;
import java.util.*;
class Solution {
    public String solution(String a, String b) {
        String answer = "";
        BigInteger intA = new BigInteger(a);
        BigInteger intB = new BigInteger(b);
        BigInteger sum = intA.add(intB);
        answer = sum.toString();
        return answer;
    }
}