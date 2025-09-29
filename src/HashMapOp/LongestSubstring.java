package HashMapOp;

//9. Longest Substring Without Repeating Characters
//Problem: Find the length of the longest substring without repeating characters.
//Solution (Sliding Window + HashMap):
import java.util.*;
public class LongestSubstring {
	public static int lengthOfLongestSubstring(String s) {
		HashMap<Character, Integer> map = new HashMap<>();
		int left = 0, maxLen = 0;
		for (int right = 0; right < s.length(); right++) {
			char c = s.charAt(right);
			if (map.containsKey(c)) {
				left = Math.max(left, map.get(c) + 1);
			}
			map.put(c, right);
			maxLen = Math.max(maxLen, right - left + 1);
		}

		return maxLen;
	}
	public static void main(String[] args) {
		System.out.println(lengthOfLongestSubstring("abcabcbb")); // 3 ("abc")
	}
}