package javaprograms5;

public class NumberofspacesgivenString {

	public static void main(String[] args) {
		
		String name="well come to java programing";
		
		
		 int count=0;
		 
		 
		 for(int i=0; i<=name.length()-1; i++) {
			 
			 
			 if(name.charAt(i)==' ' && name.charAt(i+1)!=' ') {
				 
				 count++;
			 }
		 }
		 
		 System.out.println("number of words count is:"+count);

	}

}
