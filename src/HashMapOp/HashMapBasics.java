package HashMapOp;
import java.util.HashMap;

public class HashMapBasics {
	public static void main(String[] args) {
		HashMap<String, Integer> map=new HashMap<>();


		//add key value pairs
		map.put("Alice",  25);
		map.put("Bob", 30);
		map.put("Charlie", 35);


		//get a value s
		System.out.println("Bob's age : " + map.get("Bob"));//30


		//check if key exists

		System.out.println("Contains Alice? " + map.containsKey("Alice"));//true


		//remove a key
		map.remove("Charlie");
		System.out.println("Size after removal: " + map.size());//2


	}

}
