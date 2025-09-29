package HashMapOp;

//5. Group Anagrams
//Problem: Given an array of strings, group anagrams together.
//Solution:
import java.util.*;
public class GroupAnagrams {

	public static List<List<String>> groupAnagrams(String[] strs) {
		HashMap<String, List<String>> map = new HashMap<>();
		for (String s : strs) {
			char[] chars = s.toCharArray();
			Arrays.sort(chars);
			String key = new String(chars);
			if (!map.containsKey(key)) {
				map.put(key, new ArrayList<>());
			}
			map.get(key).add(s);
		}
		return new ArrayList<>(map.values());
	}
	public static void main(String[] args) {
		String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
		System.out.println(groupAnagrams(strs));
		// Output: [[eat, tea, ate], [tan, nat], [bat]]
	}
}