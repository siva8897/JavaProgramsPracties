package javaprograms3;

public class numberofspacesgivenString {

	public static void main(String[] args) {

		String name = "well come to java programing";

		int count = 0;

		for (int i = 0; i < name.length(); i++) {

			if (name.charAt(i) == ' ' && name.charAt(i + 1) != ' ') {

				count++;
			}
		}

		System.out.println("Number of spaces give String:" + count);

	}

}
