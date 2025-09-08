package javaprograms2;

public class Stringreveachword {

	public static void main(String[] args) {

		String name = "well come to java programing";

		String revWord = "";

		String[] test = name.split(" ");

		for (int i = 0; i < test.length; i++) {

			String rev = "";

			String items = test[i];

			for (int j = items.length() - 1; j >= 0; j--) {

				rev = rev + items.charAt(j);
			}

			revWord = revWord + rev + " ";

		}
		
		System.out.println("rev each word is :"+revWord);

	}

}
