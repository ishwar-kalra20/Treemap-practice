import java.util.TreeMap;

public class Task008 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap <String,String>t=new TreeMap();
		System.out.println("Test input:");
		t.put("C1", "White ");
		t.put("C2", "Red ");
		t.put("C3", "Black ");
		t.put("C4", "Green ");
		System.out.println(t);
		System.out.println("\n");
		System.out.println("Sample Output:");
		 String greatestKey = t.firstKey();
	        String leastKey = t.lastKey();
		System.out.println("Sample output:Orginal TreeMap content:\n"+t);
		System.out.println("Greatest key:"+ greatestKey+" "+t.get(greatestKey));
		System.out.println("Least key: "+leastKey+" "+t.get(leastKey));
	}

}
