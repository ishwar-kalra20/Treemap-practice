import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

public class Task022 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap <Integer,String>t=new TreeMap();
		System.out.println("Test input:");
		t.put(10, "Red ");
		t.put(20, "Green ");
		t.put(30, "Black ");
		t.put(40, "White ");
		t.put(50, "Pink");
		System.out.println(t);
		System.out.println("\n");
		System.out.println("Sample Output:Value before poll:\n"+t);
		//System.out.println("Keys are greater than or equal to 20:\n"+t.tailMap(10, false));
		int key = 20;
	    SortedMap<Integer, String> result = t.tailMap(key,false);
	    System.out.println("Keys are greater than or equal to " + key + ": \n" + result);
	}
}
