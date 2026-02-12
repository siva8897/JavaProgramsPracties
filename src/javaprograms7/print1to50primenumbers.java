package javaprograms7;

public class print1to50primenumbers {

	public static void main(String[] args) {
		
	//Number only divisible to one and itself number that number is prime others ways not a prime number
		
		
	for(int i=1; i<=50; i++) {
		
		int count=0;
		
		for(int j=1; j<=i; j++) {
			
			if(i%j==0) 
				
				count++;
			
			
		 if(count==2) {
			
			 
				System.out.println("prime numbers:"+i);
		 }
			 
			 
		 
		
			
			
		}		
		
		
		
		

	}

}
}