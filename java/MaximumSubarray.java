/**
 * Maximum Subarray (LeetCode 53)
 *
 * Given an integer array nums, find the subarray with the largest sum
 * and return its sum.
 *
 * Approach: Kadane's algorithm. Track the best sum of a subarray ending
 * at the current index; either extend the previous subarray or start
 * fresh at the current element, whichever is larger.
 *
 * Time complexity: O(n), where n is the length of nums.
 * Space complexity: O(1).
 */
public class MaximumSubarray {

    public static int maxSubArray(int[] nums) {
        int bestEndingHere = nums[0];
        int bestSoFar = nums[0];

        for (int i = 1; i < nums.length; i++) {
            bestEndingHere = Math.max(nums[i], bestEndingHere + nums[i]);
            bestSoFar = Math.max(bestSoFar, bestEndingHere);
        }

        return bestSoFar;
    }

    public static void main(String[] args) {
        int[] nums1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(maxSubArray(nums1)); // Expected: 6

        int[] nums2 = {1};
        System.out.println(maxSubArray(nums2)); // Expected: 1

        int[] nums3 = {5, 4, -1, 7, 8};
        System.out.println(maxSubArray(nums3)); // Expected: 23
    }
}
