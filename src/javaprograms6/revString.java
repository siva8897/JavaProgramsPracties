package javaprograms6;

public class revString {

	public static void main(String[] args) {

		Stringrev();
	}

	public static void Stringrev() {

		String name = "wellcomejava";

		String rev = "";

		for (int i = name.length() - 1; i >= 0; i--) {

			rev = rev + name.charAt(i);

		}

		System.out.println("rev String is:" + rev);
	}

}
