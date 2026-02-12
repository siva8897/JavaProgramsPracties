package javaprograms8;

public class NumberofovwelsandconsontesGivenStirng {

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
		
		System.out.println(oCount);
		
		System.out.println(cCount);

	}

}