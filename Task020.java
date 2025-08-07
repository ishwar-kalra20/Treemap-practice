import java.util.Map;
import java.util.TreeMap;

public class Task020 {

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
		System.out.println("Sub map key-values: \n"+t.subMap(20, 50));
	}

}
