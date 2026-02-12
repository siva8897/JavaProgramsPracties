package javaprograms8;

public class PalandramStringorNot {

	public static void main(String[] args) {
		
		
		String name="MADAM";
		
		
		String rev="";
		
		
		String orginal_String=name;
		
		for(int i=name.length()-1; i>=0; i--) {
			
			rev=rev+name.charAt(i);
			
			
		}
		
		if(rev.equals(orginal_String)) {
			
			System.out.println("given string is palandram:"+orginal_String);
		}
		
		else {
			
			System.out.println("Given String is not palaram");
		}
		

	}

}
