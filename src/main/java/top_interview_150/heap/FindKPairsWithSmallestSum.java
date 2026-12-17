package top_interview_150.heap;

import java.util.*;

public class FindKPairsWithSmallestSum {
    // time complexity O(k * log(n))
    // space complexity O(n)
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        Queue<List<Integer>> minHeap = new PriorityQueue<>(Comparator.comparingInt(List::getFirst));
        List<List<Integer>> result = new ArrayList<>();

        // tuples (sum, nums2Index):
        for (int i = 0; i < k && i < nums1.length; i++) minHeap.add(List.of(nums1[i] + nums2[0], 0));

        while (k-- > 0) {
            List<Integer> tuple = minHeap.remove();
            int nums2Index = tuple.get(1);
            int nums2Value = nums2[nums2Index];
            int nums1Value = tuple.getFirst() - nums2[nums2Index];
            result.add(List.of(nums1Value, nums2Value));

            if (nums2Index < nums2.length - 1) minHeap.add(List.of(nums1Value + nums2[nums2Index + 1], nums2Index + 1));
        }

        return result;
    }
}
