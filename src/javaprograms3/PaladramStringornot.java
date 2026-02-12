package javaprograms3;

public class PaladramStringornot {

	public static void main(String[] args) {

		String name = "MADAM";

		String orginal_String = name;

		String rev = "";

		for (int i = name.length() - 1; i >= 0; i--) {

			rev = rev + name.charAt(i);
		}

		if (rev.equals(orginal_String)) {

			System.out.println("give string is paladram:" + orginal_String);
		}

		else {

			System.out.println("Give String is not paladram");
		}

	}

}
