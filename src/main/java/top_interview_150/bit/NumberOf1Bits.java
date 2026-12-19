package top_interview_150.bit;

public class NumberOf1Bits {
    public int hammingWeight(int n) {
        int result = 0;
        for (char c : Integer.toString(n, 2).toCharArray()) if (c == '1') result++;
        return result;
    }
}
