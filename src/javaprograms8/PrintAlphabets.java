package javaprograms8;

public class PrintAlphabets {

	public static void main(String[] args) {

		for (char i = 'a'; i <= 'z'; i++) {

			System.out.print(i);

		}

		System.out.println(" ");

		for (char i = 'z'; i >= 'a'; i--) {

			System.out.print(i);
		}

	}
}