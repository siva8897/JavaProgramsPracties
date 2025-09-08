package javaprograms1;

public class findSecondsamllestNumber {

	public static void main(String[] args) {

		int num[] = { 43, 84, 22, 47, 33, 98, 55, 34 };

		int size = num.length;

		int temp;

		for (int i = 0; i < num.length; i++) {

			for (int j = i + 1; j < num.length; j++) {

				if (num[i] <= num[j]) {

					temp = num[i];

					num[i] = num[j];

					num[j] = temp;
				}
			}
		}

		System.out.println(num[size - 2]);

	}

}
