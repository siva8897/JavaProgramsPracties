package javaprograms6;

public class PaladramStringornot {

	public static void main(String[] args) {
		
		paladram();

	}
	
	public static void paladram() {
		
		String name="MADAM";
		
		String rev="";
		
		String orginal_Str=name;
		
		for(int i=name.length()-1; i>=0; i--) {
			
			rev=rev+name.charAt(i);
		}
		
		if(rev.equals(orginal_Str)) {
			
			System.out.println("Palandram String:"+orginal_Str);
		}
		
		else {
			
			System.out.println("Not a paladram number");
		}
	}

}
