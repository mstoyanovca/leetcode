package top_interview_150.array_string;

public class JumpGame1 {
    // time complexity O(n)
    // space complexity O(1)
    public boolean canJump(int[] nums) {
        int right = nums[0];

        for (int i = 0; i < nums.length; i++) {
            if (i > right) return false;
            right = Math.max(right, i + nums[i]);
        }

        return true;
    }
}
