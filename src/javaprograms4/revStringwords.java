package javaprograms4;

public class revStringwords {

	public static void main(String[] args) {
		
		String name="well come to java";
		
	String test[]=	name.split(" ");

	String rev="";
	
	for(String t: test) {
		
	
		
		for(int i=t.length()-1; i>=0; i--) {
			
			
			rev=rev+t.charAt(i);
		}
		
		 rev = rev + " "; 
	}
	
	System.out.println("rev String:"+rev);
	}

}
