import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Longest Consecutive Sequence
 *
 * Given an unsorted array of integers, return the length of the longest
 * run of consecutive integers. The run does not need to be contiguous
 * in the original array.
 *
 * Approach: put every value in a HashSet for O(1) lookups. Only start
 * counting a run at a value x when x - 1 is absent, so each run is
 * counted exactly once from its first element.
 *
 * Time complexity:  O(n) - each value is visited a constant number of times
 * Space complexity: O(n) - for the HashSet
 */
public class LongestConsecutiveSequence {

    public static int longestConsecutive(int[] nums) {
        Set<Integer> values = new HashSet<>();
        for (int num : nums) {
            values.add(num);
        }

        int best = 0;
        for (int num : values) {
            // Start only at the beginning of a run.
            if (!values.contains(num - 1)) {
                int length = 1;
                while (values.contains(num + length)) {
                    length++;
                }
                best = Math.max(best, length);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int[][] tests = {
            {100, 4, 200, 1, 3, 2},          // 1,2,3,4 -> 4
            {0, 3, 7, 2, 5, 8, 4, 6, 0, 1},  // 0..8 -> 9
            {},                               // empty -> 0
            {9, 9, 9},                        // duplicates -> 1
        };
        for (int[] test : tests) {
            System.out.println(Arrays.toString(test)
                    + " -> " + longestConsecutive(test));
        }
    }
}
