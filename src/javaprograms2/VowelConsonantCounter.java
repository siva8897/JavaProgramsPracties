package javaprograms2;

public class VowelConsonantCounter {

	public static void main(String[] args) {

		String name = "wellcometojava";

		String test = name.toLowerCase();
		
		  int vowels = 0;
		  
	      int consonants = 0;

		for (int i = 0; i < test.length(); i++) {

			char ch = test.charAt(i);
			
			if(Character.isLetter(ch)) {
				
				if(isVowel(ch)) {
					
					vowels++;
					
					System.out.println(ch + " is a vowel");
			}
				
				else {
					
					consonants++;
					
					System.out.println(ch + " is a consonant");
				}

		}

	}
		
		System.out.println("total vowels:"+vowels);
		
		System.out.println("total consonants:"+consonants);
			
			
		}
	
	public static boolean isVowel(char ch) {
		
		return "aeiou".indexOf(ch)!=-1;
	}
	
	//System.out.println(isVowel('a'));  // true
	//System.out.println(isVowel('b'));  // false
	//System.out.println(isVowel('e'));  // true

}
