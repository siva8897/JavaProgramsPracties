package javaprograms8;

public class removeduplicateElementsGivenArray {

	public static void main(String[] args) {
		
		
		int num[]= {34,54,34,43,66,43,87,57};
		
		
		for(int i=0; i<num.length; i++) {
			
			int count=0;
			
			for(int j=0; j<num.length; j++) {
				
				if(num[i]==num[j]) {
					
					count++;
				}
				
				
			}
			
			if(count==1) {
				
				System.out.println("remove duplicates:"+num[i]);
			}
		}

	}

}
