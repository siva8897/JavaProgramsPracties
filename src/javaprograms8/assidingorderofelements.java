package javaprograms8;

public class assidingorderofelements {

	public static void main(String[] args) {
		
		
		int num[]= {84,82,76,23,76,12,90};
		
		int temp=0;
		
		
		for(int i=0; i<num.length; i++) {
			
			for(int j=i+1; j<num.length; j++) {
				
				if(num[i]>num[j]) {
					
					temp=num[i];
					
					num[i]=num[j];
					
					num[j]=temp;
				}
			}
			
			System.out.println("assinding order of elements:"+num[i]);
		}

	}

}
