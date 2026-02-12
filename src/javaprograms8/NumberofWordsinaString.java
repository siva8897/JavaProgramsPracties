package javaprograms8;

import java.util.Scanner;

public class NumberofWordsinaString {

	public static void main(String[] args) {

		System.out.println("Enter word");

		Scanner sc = new Scanner(System.in);

		String test = sc.next();

		int count = 0;
		for (int i = 0; i < test.length() - 1; i++) {

			if ((test.charAt(i) == ' ') && (test.charAt(i + 1) != ' ')) {

				count++;
			}

		}

		System.out.println("number of words given String is" + count);

		sc.close();
	}

}
