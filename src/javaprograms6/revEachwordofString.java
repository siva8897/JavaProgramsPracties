package javaprograms6;

public class revEachwordofString {

	public static void main(String[] args) {

		revEachWord();
	}

	public static void revEachWord() {

		String name = "well come to java programing";

		String[] test = name.split(" ");
		String wordRev = "";

		for (String t : test) {

			String rev = "";

			for (int i = t.length() - 1; i >= 0; i--) {

				rev = rev + t.charAt(i);

			}

			wordRev = wordRev + rev + " ";

		}

		System.out.println("revWord is:" + wordRev);
	}

}
