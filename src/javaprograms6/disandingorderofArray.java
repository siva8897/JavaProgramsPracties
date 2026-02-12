package javaprograms6;

public class disandingorderofArray {

	public static void main(String[] args) {
		
		int num[]= {47,98,39,45,24,56,39};
		
		int temp=0;
	
		for(int i=0; i<num.length; i++) { //  0,7 
			
			
			for(int j=i+1; j<num.length; j++) {  //1 7
				
				if(num[i]<=num[j]) { // 47
					
					temp=num[i];
					
					num[i]=num[j];
					
					num[j]=temp;
					
				}
				else {
					System.out.println("condition is not satisfied");
				}
				
				
			}
			
			System.out.println(num[i]);
		}

	}

}
