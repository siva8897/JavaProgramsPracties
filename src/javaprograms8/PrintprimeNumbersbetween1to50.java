package javaprograms8;

public class PrintprimeNumbersbetween1to50 {

	public static void main(String[] args) {
		
		
		//number is divisable by one and itsalfe number
		
		
		for(int i=1; i<=50; i++) {
			
			int count=0;
			
			for(int j=1; j<=50; j++) {
				
				
				if(i%j==0) {
					
					count++;
				}
			}
			
			if(count==2) {
				
				System.out.println("print prime numbers:"+i);
			}
		}

	}

}
