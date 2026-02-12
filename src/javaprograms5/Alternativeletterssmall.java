package javaprograms5;

public class Alternativeletterssmall {

	public static void main(String[] args) {

		String name = "INDIA";

		char ch[] = name.toCharArray();

		for (char i = 0; i < ch.length; i++) {

			if (i % 2 == 0) {

				ch[i] = Character.toLowerCase(ch[i]);
			}

			else {

				ch[i] = Character.toUpperCase(ch[i]);
			}
		}
		
		String output= new String(ch);
		
		System.out.println(output);

	}

}
