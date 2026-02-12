package javaprograms6;

public class findSecondLargestNumberofarray {

	public static void main(String[] args) {

		int num[] = { 47, 98, 55, 33, 87, 42, 12 };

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

		System.out.println("Second largestNumbers is:" + num[size - 2]);

	}

}
