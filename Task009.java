import java.util.TreeMap;

public class Task009 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap <String,String>t=new TreeMap();
		System.out.println("Test input:");
		t.put("C1", "Green ");
		t.put("C2", "Red ");
		t.put("C3", "White ");
		t.put("C4", "Black ");
		System.out.println(t);
		System.out.println("\n");
		System.out.println("Sample Output:");
		 String greatestKey = t.firstKey();
	       String leastKey = t.lastKey();
		System.out.println("Sample output:Orginal TreeMap content:\n"+t);
		System.out.println("Greatest key:"+ greatestKey);
		System.out.println("Least key: "+leastKey);
	}

}
