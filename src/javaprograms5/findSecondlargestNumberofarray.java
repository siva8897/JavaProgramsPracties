package javaprograms5;

public class findSecondlargestNumberofarray {

	public static void main(String[] args) {
		
		int num[]= {42,54,64,22,12,67,47,98};
		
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
