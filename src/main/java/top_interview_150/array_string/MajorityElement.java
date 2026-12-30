package top_interview_150.array_string;

import java.util.Arrays;

public class MajorityElement {
    // time complexity O(n * log(n))
    // space complexity O(1)
    // the Boyer-Moore Voting Algorithm gives O(n) time
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int counter = 1;

        Arrays.sort(nums);

        for (int i = 1; i < n; i++) {
            if (nums[i] == nums[i - 1]) {
                counter++;
                if (counter > n / 2) {
                    return nums[i];
                }
            } else if (nums[i] > nums[i - 1]) {
                counter = 1;
            }
        }

        return nums[0];
    }
}
