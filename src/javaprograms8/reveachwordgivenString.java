package javaprograms8;

public class reveachwordgivenString {

	public static void main(String[] args) {

		String name = "well come to java";

		String wordRev = "";

		String[] test = name.split(" ");

		for (String t : test) {

			String rev = "";

			String testing = t;

			for (int i = testing.length() - 1; i >= 0; i--) {

				rev = rev + testing.charAt(i);
			}
			wordRev = wordRev + rev + " ";
		}
		System.out.println(wordRev);
	}

}
