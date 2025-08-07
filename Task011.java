import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Task011 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap <Integer,String>t=new TreeMap();
		System.out.println("Test input:");
		t.put(10, "Red ");
		t.put(20, "Green ");
		t.put(40, "Black ");
		t.put(50, "White ");
		t.put(60, "Pink");
		System.out.println(t);
		System.out.println("\n");
		System.out.println("Sample Output:");
		System.out.println("Sample Output:Orginal TreeMap content:\n"+t);
		int[] testKeys = {10, 30, 70};
        for (int key : testKeys) {
            Map.Entry<Integer, String> entry = t.floorEntry(key);
            System.out.println("Checking the entry for " + key + ":");
            if (entry != null) {
                System.out.println("Value is: " + entry.getKey() + "=" + entry.getValue());
            } else {
                System.out.println("No entry found for key <= " + key);
            }
        }
	}
}
