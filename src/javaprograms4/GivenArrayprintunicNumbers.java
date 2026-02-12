package javaprograms4;

public class GivenArrayprintunicNumbers {

	public static void main(String[] args) {
		
		int num[]= {89,32,12,32,65,76,34,76};
		
		
		for(int i=0; i<num.length; i++) {
			
			boolean unic=true;
			
			for(int j=0; j<num.length; j++) {
				
				if(i!=j && num[i]==num[j] ) {
					
					unic=false;
					
					
				}
			}
			
			if(unic) {
				
				System.out.println(num[i]);
			}
		}

	}

}
