package javaprograms7;

public class revString {

	public static void main(String[] args) {
		
		
		String name="wellcome";
		
		String rev="";
		
		
		for(int i=name.length()-1; i>=0; i--) {
			
			rev=rev+name.charAt(i);
		}

		
		System.out.println("rev word is:"+rev);
	}

}
