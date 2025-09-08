package javaprograms1;

public class PrimeNumbers {

	public static void main(String[] args) {

		// prime numbers 2,3,5,7,11

		for (int i = 2; i <= 50; i++) {

			int count = 0;

			for (int j = 1; j <= i; j++) {

				if (i % j == 0) {

					count++;
				}
			}

			if (count == 2) {

				System.out.println(i);
			}
		}

	}

}
