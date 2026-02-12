package javaprograms2;

public class findsecondlargestnumber {

	public static void main(String[] args) {

		int num[] = { 38, 98, 77, 32, 44, 29, 49 };

		int size = num.length;

		int temp = 0;

		for (int i = 0; i < num.length; i++) {

			for (int j = i + 1; j < num.length; j++) {

				if (num[i] > num[j]) {

					temp = num[i];

					num[i] = num[j];

					num[j] = temp;

				}
			}

		}

		System.out.println(num[size - 2]);

	}

}
