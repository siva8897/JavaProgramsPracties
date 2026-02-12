package javaprograms5;

public class countnumberofovewelsandconsontes {

	public static void main(String[] args) {
		
		String name="wellcometojava";
		
		int oCount=0;
		
		int cCount=0;
		
		for(int i=0; i<name.length(); i++) {
			
			if(name.charAt(i)=='a' || name.charAt(i)=='e' || name.charAt(i)=='i' || name.charAt(i)=='o' || name.charAt(i)=='u') {
				
				oCount++;
			}
			
			else if(name.charAt(i)>='a' && name.charAt(i)<='z') {
				
				cCount++;
			}
		}

		
		System.out.println("Consont Count is:"+cCount);
		
		System.out.println("Ovowel Count is:"+oCount);
	}

}
