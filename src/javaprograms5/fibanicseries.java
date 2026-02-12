package javaprograms5;

public class fibanicseries {

	public static void main(String[] args) {

		int f = 0;

		int f1 = 1;

		int f3;

		System.out.println("fibanicseries is" + f + " " + f1);

		for (int i = 2; i <= 10; i++) {

			f3 = f + f1;

			f = f1;

			f1 = f3;

			System.out.println("fibanic series is:" + f3);
		}

	}

}
