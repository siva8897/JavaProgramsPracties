package javaprograms5;

public class LargestandsmallestNumberofarray {

	public static void main(String[] args) {

		int num[] = { 34, 84, 87, 54, 93, 24, 55 };

		int largest = num[0];

		int smallest = num[0];

		for (int i = 0; i < num.length; i++) {

			if (num[i] > largest) {

				largest = num[i];
			}

			if (num[i] < smallest) {

				smallest = num[i];
			}
		}

		System.out.println("largestnumber is:" + largest);

		System.out.println("smallest number is:" + smallest);

	}

}
