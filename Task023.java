import java.util.Map;
import java.util.TreeMap;

public class Task023 {
	public static void main(String[] args) {
		TreeMap <Integer,String>t=new TreeMap();
		System.out.println("Test input:");
		t.put(10, "Red ");
		t.put(20, "Green ");
		t.put(30, "Black ");
		t.put(40, "White ");
		t.put(50, "Pink");
		System.out.println(t);
		System.out.println("\n");
		System.out.println("Sample Output:Orginal TreeMap content :"+t);
		int test[]={20,40,50};
		for(int key : test){
			Map.Entry<Integer, String> entry=t.floorEntry(key);
			System.out.println("Keys greater than or equal to : "+key);
			if(entry != null){
				System.out.println(entry.getKey()+"="+entry.getValue());
			}
			else{
				System.out.println("no");
			}
		}
}
}