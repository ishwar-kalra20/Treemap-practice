import java.util.Map;
import java.util.TreeMap;

public class Task010 {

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
		System.out.println("Sample Output:Orginal TreeMap content: \n"+t);
		System.out.println("Reverse order view of the keys: ");
		for(Map.Entry<String, String> entry : t.entrySet())
		{
			System.out.print(entry.getKey()+" ");
		}
		

	}

}
