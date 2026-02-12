package javaprograms8;

public class PrintuniccharatersGivenString {

	public static void main(String[] args) {
		
		String name="wellcometojava";
		
		
		for(int i=0; i<name.length(); i++) {
			
			boolean unic=true;
			
			for(int j=i+1; j<name.length(); j++) {
				
				if(i!=j &&(name.charAt(i)==name.charAt(j))) {
					
					unic=false;
				}
			}
			
			if(unic) {
				
				System.out.println("unic charaters:"+name.charAt(i));
			}
		}

	}

}
