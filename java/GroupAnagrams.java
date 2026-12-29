import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Group Anagrams
 *
 * Given an array of strings, group the anagrams together.
 * Two strings are anagrams if they contain the same letters
 * with the same frequencies.
 *
 * Approach: Use a HashMap where the key is a canonical signature
 * of each word (its letters sorted) and the value is the list of
 * words sharing that signature. Anagrams always produce the same
 * sorted signature, so they land in the same group.
 *
 * Time complexity: O(n * k log k), where n is the number of words
 *                  and k is the maximum word length (sorting each word)
 * Space complexity: O(n * k) for storing all words in the map
 */
public class GroupAnagrams {

    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();

        for (String word : strs) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String signature = new String(letters);

            groups.computeIfAbsent(signature, key -> new ArrayList<>()).add(word);
        }

        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        String[] input = {"eat", "tea", "tan", "ate", "nat", "bat"};
        // Expected groups (order may vary): [eat, tea, ate], [tan, nat], [bat]
        System.out.println(groupAnagrams(input));

        System.out.println(groupAnagrams(new String[]{""})); // [[]]
        System.out.println(groupAnagrams(new String[]{"a"})); // [[a]]
    }
}
