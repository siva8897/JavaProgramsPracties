package javaprograms7;

public class RemoveDupliactesGivenString {

	public static void main(String[] args) {
	
		
		String test[]= {"siva", "rama", "puneeth","siva","nehal","rama"};
		
		
		for(int i=0; i<test.length; i++) {
			
			int count=0;
			
			for(int j=0; j<test.length; j++) {
				
				if(test[i]==test[j]) {
					
					count++;
				}
			}
			
			if(count==1) {
				
				System.out.println("print unic elements give String:"+test[i]);
			}
		}

	}

}
