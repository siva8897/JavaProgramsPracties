package javaprograms1;

public class givenStringcheeckingvowelornot {

	public static void main(String[] args) {
	
		
		String name="wellcometojava";
		
		int vowels_count=0;
		
		int constont_count=0;
		
	char[] ch=	name.toCharArray();
	
	for(int i=0; i<ch.length; i++) {
		
		if(Character.isLetter(ch[i])) {
			
			if(isvowel(ch[i])) {
				
				 vowels_count++;
				 
				 System.out.println("vowel is:"+ch[i]);
			}
			
			else {
				
				System.out.println("consont is:"+ch[i]);
			}
		}
	}

	}
	
	public static boolean isvowel(char ch) {
		
	return	"aeiou".indexOf(ch) !=-1;
	}

}
