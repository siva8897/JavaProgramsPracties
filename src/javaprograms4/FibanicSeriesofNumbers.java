package javaprograms4;

public class FibanicSeriesofNumbers {

	public static void main(String[] args) {

		int f = 0;

		int f1 = 1;

		int f2;

		System.out.println("fibanic series:" + f + " " + f1);

		for (int i = 2; i <= 10; i++) {

			f2 = f + f1;

			f = f1;

			f1 = f2;

			System.out.println("fibanic series is:" + f2);
		}

	}

}
