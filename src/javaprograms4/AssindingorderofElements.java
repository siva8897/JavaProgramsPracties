package javaprograms4;

public class AssindingorderofElements {

	public static void main(String[] args) {
		
		
		int num[]= {74,84,74,35,29,44,87,46};
		
		int temp=0;
		
		for(int i=0; i<num.length; i++) {
			
			for(int j=i+1; j<num.length; j++) {
				
				if(num[i]>num[j]) {
					
					temp=num[i];
					
					num[i]=num[j];
					
					num[j]=temp;
				}
			}
			
			
			System.out.println("Assinding order of elements:"+num[i]);
		}

	}

}
