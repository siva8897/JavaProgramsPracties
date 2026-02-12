package javaprograms3;

public class givenarraylargestandsmallestNumber {

	public static void main(String[] args) {
		
		
		int num[]= {83,73,32,23,45,23,39};
		
		int largest=0;
		
		int smallest=0;
		
		for(int i=0; i<num.length; i++) {
			
			if(num[i]>=largest) {
				
				largest=num[i];
			}
			
			 if(num[i]<=smallest) {
				
				smallest=num[i];
				
			}
		}

		System.out.println("smallest number is:"+smallest);
		
		System.out.println("largest number is:"+largest);
	}

}
