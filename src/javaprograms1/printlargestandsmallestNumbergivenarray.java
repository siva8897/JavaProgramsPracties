package javaprograms1;

public class printlargestandsmallestNumbergivenarray {

	public static void main(String[] args) {
	
		int num[]= {33,53,94,44,64,22,52};
		
		int largest=num[0];
		
		int smallest=num[0];
		
		for(int i=0; i<num.length; i++) {
			
			if(num[i]>largest) {
				
				largest=num[i];
			}
			
			
			if(num[i]<smallest) {
				
				smallest=num[i];
			}
		}
		
		System.out.println("largest number is:"+largest);
		
		System.out.println("samest number is:"+smallest);

	}

}
