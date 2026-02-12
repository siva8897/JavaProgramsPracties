package javaprograms4;

public class RemoveDuplicatewordsGivenString {

	public static void main(String[] args) {
		
		String name[]= {"pythan", "java", "selenium", "java", "TestNG", "selenium"};
		
		
		for(int i=0; i<name.length; i++) {
			
			boolean unic=true;
			
			for(int j=0; j<name.length; j++) {
				
			
				if(i!=j && name[i]==name[j]) {
					
					unic=false;
				}
			}
			
			if(unic) {
				
				System.out.println(name[i]);
			}
		}

	}

}
