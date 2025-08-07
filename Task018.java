import java.util.Map;
import java.util.TreeMap;

public class Task018 {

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
		System.out.println("Sample Output:Value before poll:\n"+t);
		Map.Entry<Integer,String> entry = t.pollLastEntry();
		if(entry != null){
        System.out.println("Value returned : "+entry.getKey()+" = "+entry.getValue());
		}
		System.out.println("Value after poll: \n"+t);
	}

}
