package javaprograms3;

public class FindtheSecondsmallestNumber {

	public static void main(String[] args) {
		
		int num[]= {83,77,33,23,43,32,87,44};
		
		int temp=0;
		
		int size=num.length;
		
		for(int i=0; i<num.length; i++) {
			
			for(int j=i+1; j<num.length; j++) {
				
				if(num[i]<num[j]) {
					
					temp=num[i];
					
					num[i]=num[j];
					
					num[j]=temp;
				}
			}
		}
		
		System.out.println("second smallest number of array:"+num[size-2]);
	}

}
