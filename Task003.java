import java.util.Scanner;
import java.util.TreeMap;

public class Task003 {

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
		System.out.println(t);
		 Scanner sc = new Scanner(System.in);
		 for(int i=0;i<2;i++){
	     System.out.print("Enter key to search: ");
	     String key = sc.nextLine();
		if(t.containsKey(key)){
			System.out.println("The Tree Map contains key "+t.get(key));
		}
		else{
			System.out.println("The TreeMap does not contain key "+t.get(key));
		}
		 }
	}

}
