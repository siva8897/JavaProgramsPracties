package javaprograms4;

public class NumberofspacegivenString {

	public static void main(String[] args) {

		String name = "well come to java programming";

		int count = 0;

		for (int i = 0; i < name.length(); i++) {

			if (name.charAt(i) == ' ' && name.charAt(i + 1) != ' ') {

				count++;
			}
		}

		System.out.println("number of spaces:" + count);
	}

}
