import java.util.TreeMap;

public class Task002 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap <String,String>t=new TreeMap();
		System.out.println("Test input:");
		t.put("C1", "Red ");
		t.put("C2", "Green ");
		t.put("C3", "Black ");
		t.put("C4", "White ");
		t.put("C5", "Blue ");
		System.out.println(t);
		TreeMap <String,String>t1=new TreeMap();
		t1.put("A1", "Orange ");
		t1.put("A2", "Pink ");
		System.out.println(t1);
		System.out.println("Sample Output:Tree Map 1: \n"+t);
		System.out.println("Tree Map 2:\n"+t1);
		t1.putAll(t);
		System.out.println("After coping map2 to map1: \n"+t1);
	}

}
