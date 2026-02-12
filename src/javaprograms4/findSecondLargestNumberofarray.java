package javaprograms4;

public class findSecondLargestNumberofarray {

	public static void main(String[] args) {

		int num[] = { 34, 87, 32, 66, 45, 78, 43, 55 };

		int size = num.length;

		int temp = 0;

		for (int i = 0; i <= num.length; i++) {

			for (int j = i + 1; j < num.length; j++) {

				if (num[i] > num[j]) {

					temp = num[i];

					num[i] = num[j];

					num[j] = temp;

				}
			}
		}

		System.out.println("second largest number of array:" + num[size - 2]);
	}

}
