package top_interview_150.array_string;

public class JumpGame2 {
    // time complexity O(n)
    // space complexity O(1)
    public int jump(int[] nums) {
        int left = 0;
        int right = 0;
        int minJumps = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            right = Math.max(right, i + nums[i]);
            if (left == i) {
                minJumps++;
                left = right;
            }
        }

        return minJumps;
    }
}
