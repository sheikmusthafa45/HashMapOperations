package HashMapOp;
//
//2. Count Character Frequencies
//Problem: Given a string, count the frequency of each character.
//Solution:

import java.util.HashMap;
public class CharFrequency {
	public static void main(String[] args) {
		String str = "hello world";

		HashMap<Character, Integer> freq = new HashMap<>();

		for (char c : str.toCharArray()) {

			freq.put(c, freq.getOrDefault(c, 0) + 1);

		}

		System.out.println(freq); // { =1, r=1, d=1, e=1, w=1, h=1, l=3, o=2}
	}

}