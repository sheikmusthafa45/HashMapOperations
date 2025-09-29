package HashMapOp;

//7. Sort HashMap by Value
//Problem: Sort a HashMap by its values in descending order.
//Solution:
import java.util.*;
import java.util.stream.*;
public class SortHashMapByValue {
	public static void main(String[] args) {
		HashMap<String, Integer> map = new HashMap<>();
		map.put("Alice", 25);
		map.put("Bob", 30);
		map.put("Charlie", 20);
		// Sort by value (descending)
		List<Object> sorted = map.entrySet().stream().sorted((a, b) -> b.getValue() - a.getValue()).collect(Collectors.toList());
		System.out.println(sorted); // [Bob=30, Alice=25, Charlie=20]
	}
}