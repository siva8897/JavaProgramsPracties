package javaprograms3;

public class Fibanicseries {

	public static void main(String[] args) {
	
		int f=1;
		
		int f1=2;
		
		int f2;
		
		
		for(int i=0; i<=8; i++) {
			
			f2=f+f1;
			
			f=f1;
			
			f1=f2;
			
			System.out.println("fibanic series is:"+f2);
		}

		
			
	
	}

}
