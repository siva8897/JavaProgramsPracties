package javaprograms1;

public class findsecondLargestNumber {

	public static void main(String[] args) {

		int num[] = { 83, 34, 84, 22, 54, 46, 42, 85, 39 };

		int temp;

		int size = num.length;

		for (int i = 0; i < num.length; i++) {

			for (int j = i + 1; j < num.length; j++) {

				if (num[i] >= num[j]) {

					temp = num[i];

					num[i] = num[j];

					num[j] = temp;
				}
			}

		}
		System.out.println(num[size - 2]);
	}

}
