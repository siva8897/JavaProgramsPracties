package javaprograms3;

public class PrintSecondlargestNumberofarray {

	public static void main(String[] args) {
		
		int num[]= {39,98,48,44,12,49,33,29};
		
		int size=num.length;
		
		int temp=0;
		
		for(int i=0; i<num.length; i++) {
			
			for(int j=i+1; j<num.length; j++) {
				
				
				if(num[i]>num[j]) {
					
					temp=num[i];
					
					num[i]=num[j];
					
					num[j]=temp;
				}
				
			}
			
			
		}
		
		System.out.println(num[size-2]);

	}

}
