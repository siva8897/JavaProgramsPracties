package javaprograms8;

public class secondLargestNumberofarray {

	public static void main(String[] args) {

		int num[] = { 93, 83, 54, 22, 85, 96 };

		int temp = 0;

		int size = num.length;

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
