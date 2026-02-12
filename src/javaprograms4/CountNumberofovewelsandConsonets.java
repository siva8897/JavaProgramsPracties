package javaprograms4;

public class CountNumberofovewelsandConsonets {

	public static void main(String[] args) {
		
		String name="wellcomejava";
		
		int oCount=0;
		
		int cCount=0;
		
		
		for(int i=0; i<name.length(); i++) {
			
			if(name.charAt(i)=='a' || name.charAt(i)=='e' || name.charAt(i)=='i' || name.charAt(i)=='o'|| name.charAt(i)=='u') {
				
				oCount++;
				
			}
			
			else if(name.charAt(i)>='a' && name.charAt(i)<='z') {
				
				cCount++;
			}
		}
		
		System.out.println("ovwell count is:"+oCount);
		
		System.out.println("Consont count is:"+cCount);
		
		}

}
