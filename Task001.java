import java.util.Map;
import java.util.TreeMap;


public class Task001 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap <Integer,String>t=new TreeMap();
		t.put(1, "Red ");
		t.put(2, "Green ");
		t.put(3, "Black ");
		t.put(4, "White ");
		t.put(5, "Blue ");
		System.out.println("Test input:");
		for(Map.Entry<Integer,String> a : t.entrySet()){
			 System.out.print(a.getKey() + " " + a.getValue());
		}
		System.out.println();
		System.out.println("\nSample Output :");
		for(Map.Entry<Integer,String> a : t.entrySet()){
			 System.out.println(a.getKey() + "=>" + a.getValue());
		}
		

	}

}
