package javaprograms5;

public class Disandingorderofarray {

	public static void main(String[] args) {
		
		int num[]= {34,87,42,98,54,35,88};
		
		int temp=0;
		
		
		for(int i=0; i<num.length; i++) {
			
			for(int j=i+1; j<num.length; j++) {
				
				if(num[i]<num[j]) {
					
					temp=num[i];
					
					num[i]=num[j];
					
					num[j]=temp;
				}
			}
			System.out.println("Disanding order of elements:"+num[i]);
		}

	}

}
