package javaprograms8;

public class fibanicseriesProgram {

	public static void main(String[] args) {
		
		int f=0;
		
		int f1=1;
		
		int f2;
		
		for(int i=2; i<=10; i++) {
			
			f2=f+f1;
			
			f=f1;
			
			f1=f2;
			
			System.out.println("fibanic serices is:"+f2);
		}

		
	
	}

}
