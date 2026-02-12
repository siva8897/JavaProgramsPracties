package javaprograms2;

public class print1to50primenumbers {

	public static void main(String[] args) {
	
		//number is divisible by 1 and it self number
		
		for(int i=1; i<=50; i++) {
			
			int count=0;
			
			for(int j=1; j<=i; j++) {
				
				if(i%j==0) {
					
					count++;
				}
			}
			
			if(count==2) {
				
				System.out.println("1 to 50 prime numbers:"+i);
			}
		}

	}

}
