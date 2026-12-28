/**
 * Valid Anagram
 *
 * Given two strings s and t, return true if t is an anagram of s.
 *
 * Approach: Count character frequencies in s, then decrement for t.
 * All counts must end at zero.
 *
 * Time complexity: O(n)
 * Space complexity: O(1) for lowercase English letters
 */
public class ValidAnagram {

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("anagram", "nagaram")); // true
        System.out.println(isAnagram("rat", "car")); // false
    }
}
