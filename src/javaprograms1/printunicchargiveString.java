package javaprograms1;

public class printunicchargiveString {

	public static void main(String[] args) {

		String name = "wellcomejava";

		char[] ch = name.toCharArray();

		for (int i = 0; i < ch.length; i++) {
			
			boolean unic=true;

			for (int j = 0; j < ch.length; j++) {

				if (i != j && ch[i] == ch[j]) {

					
					unic=false;
					
				}
			}
			
			if(unic) {
				
				System.out.println("unic charaters:"+ch[i]);
			}
		}

	}

}
