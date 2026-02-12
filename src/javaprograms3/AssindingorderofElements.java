package javaprograms3;

public class AssindingorderofElements {

	public static void main(String[] args) {
		
		
		int num[]= {38,39,74,88,23,78,32,34,25};
		
		
		int temp=0;
		
		
		for(int i=0; i<num.length; i++) {
			
			for(int j=i+1; j<num.length; j++) {
				
				if(num[i]>num[j]) {
					
					temp=num[i];
					
					num[i]=num[j];
					
					num[j]=temp;
				}
			}
			
			System.out.println("Assding order of elements:"+num[i]);
		}
		

	}

}
