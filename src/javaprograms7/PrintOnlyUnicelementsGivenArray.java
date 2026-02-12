package javaprograms7;

public class PrintOnlyUnicelementsGivenArray {

	public static void main(String[] args) {

		
		int num[] ={98,45,48,34,98,45,44};
		
		for(int i=0; i<num.length; i++) {
			
			int count=0;
			
			
			for(int j=0; j<num.length; j++) {
				
				
				if(num[i]==num[j]) {
					
					count++;
				}
			}
			
			if(count==1) {
				
				System.out.println("unic elements Given Array:"+num[i]);
			}
		}
		
		
		

	}

}