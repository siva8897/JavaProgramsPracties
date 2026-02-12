package javaprograms8;

public class Stringrev {

	public static void main(String[] args) {
	
		
		String name="radiant";
		
		String rev="";
		
		for(int i=name.length()-1; i>=0; i--) {
			
			rev=rev+name.charAt(i);
		}
		
		System.out.println("String rev is:"+rev);

	}

}
