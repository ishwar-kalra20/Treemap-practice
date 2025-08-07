import java.util.Scanner;
import java.util.TreeMap;

public class Task004 {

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
		Scanner s=new Scanner(System.in);
		for(int i=0;i<2;i++){
		System.out.print("Enter value to find : ");
		String v=s.nextLine();
		if(t.containsValue(v)){
			System.out.println("The TreeMap contains value "+v);
		}
		else{
			System.out.println("The TreeMap does not contain value "+v);
		}
		}
	}

}
