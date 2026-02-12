package javaprograms3;

public class FindSecodlargestNumber {

	public static void main(String[] args) {
		
		int num[]= {38,73,33,99,12,48,43,23};
		
		int temp=0;
		
		int size=num.length;
		
		for(int i=0; i<num.length; i++) {
			
			for(int j=i+1; j<num.length; j++) {
				
				if(num[i]>num[j]) {
					
					temp=num[i];
					
					num[i]=num[j];
					
					num[j]=temp;
				}
			}
		}

		System.out.println("second largest number of given array:"+num[size-2]);
	}

}
