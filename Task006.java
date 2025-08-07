import java.util.TreeMap;

public class Task006 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap <String,String>t=new TreeMap();
		System.out.println("Test input:");
		t.put("C1", "Red ");
		t.put("C2", "Green ");
		t.put("C3", "Black ");
		t.put("C4", "White ");
		System.out.println(t);
		System.out.println("\n");
		System.out.println("Sample Output:");
		System.out.println("Sample Output:Orginal TreeMap content\n"+t);
		t.clear();
		System.out.println("The New map:"+t);
	}

}
