package javaprograms1;

public class alternativeletterscaptial {

	public static void main(String[] args) {

		String name = "india";

		char ch[] = name.toCharArray();

		for (int i = 0; i < ch.length; i++) {

			if (i % 2 == 0) {

				ch[i] = Character.toLowerCase(ch[i]);

			}

			else {

				ch[i] = Character.toUpperCase(ch[i]);
			}

		}
		String output = new String(ch);

		System.out.println(output);
	}
}