package javaprograms5;

public class removeduplicatenumbersgivenArray {

	public static void main(String[] args) {
		
		
		int num[]= {84,74,66,44,23,55,33,84,55 };
		
		
		for(int i=0; i<num.length; i++) {
			
			boolean unic=true;
			
			for(int j=0; j<num.length; j++) {
				
				if(i!=j && num[i]==num[j]) {
					
					unic=false;
				}
			}
			
			if(unic) {
				
				System.out.println(num[i]);
			}
		}

	}

}