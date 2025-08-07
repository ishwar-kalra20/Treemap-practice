import java.util.TreeMap;

public class Task016 {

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
		System.out.println("Sample Output:Orginal TreeMap content:\n"+t);
		System.out.println("Orginal TreeMap content: \n"+t.keySet());
		
	}

}
