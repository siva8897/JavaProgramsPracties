package javaprograms4;

public class revEachWordofString {

	public static void main(String[] args) {

		String name = "well come to java";

		String wordRev = "";

		String test[] = name.split(" ");

		for (String j : test) {

			String rev = "";

			for (int i = j.length() - 1; i >= 0; i--) {

				rev = rev + j.charAt(i);
			}

			wordRev=wordRev+rev+" ";
		}
		
		System.out.println("rev each word is:"+wordRev); 
	}
}