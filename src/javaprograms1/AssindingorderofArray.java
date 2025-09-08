package javaprograms1;

public class AssindingorderofArray {

	public static void main(String[] args) {
		
		int[] num= {23,45,56,24,78,76,99,42};

		int temp;
		
		
		for(int i=0; i<num.length; i++) {
			
			for(int j=i+1; j<num.length; j++) {
				
				if(num[i]>=num[j]) {
					
					temp=num[i];
					
					num[i]=num[j];
					
					num[j]=temp;
				}
			}
			
			System.out.println("Assing order of elements:"+num[i]);
		}
		
	}

}
