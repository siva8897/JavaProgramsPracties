package javaprograms6;

public class removeDuplicateElementsGiveArray {

	public static void main(String[] args) {
		
		int num[]= {43,98,44,29,12,57,34};
		
		
		int max=num[0];
		
		int min=num[0];
		
		
		for(int i=0; i<num.length; i++) {
			
			if(num[i]>max) {
				
				 max = num[i];
			}
			
			if(num[i]<min) {
				
				num[i]=min;
			}
		}
		
		System.out.println("mix number is:"+max);
		
		System.out.println("min number is:"+min);

	}

}
