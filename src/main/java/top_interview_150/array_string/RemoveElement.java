package top_interview_150.array_string;

public class RemoveElement {
    // time complexity O(n)
    // space complexity O(1)
    public int removeElement(int[] nums, int val) {
        int n = nums.length;
        int k = n - 1;

        for (int i = 0; i < n && i <= k; i++) {
            if (nums[i] == val) {
                while (k > i && nums[k] == val) {
                    k--;
                }
                nums[i] = nums[k];
                nums[k] = val;
                k--;
            }
        }

        return k + 1;
    }
}
