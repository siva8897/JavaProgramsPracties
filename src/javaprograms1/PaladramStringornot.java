package javaprograms1;

public class PaladramStringornot {

	public static void main(String[] args) {
		
		String name="MADAM";
		
		String rev="";
		
		String orginal_String=name;
		
		for(int i=name.length()-1; i>=0; i--) {
			
			rev=rev+name.charAt(i);
			
		}
		
		if(orginal_String.equals(rev)) {
			
			System.out.println("Give String is paladram:"+orginal_String);
		}
		
		else {
			
			System.out.println("Given String is not paladram");
		}

	}

}
