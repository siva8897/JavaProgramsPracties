package javaprograms8;

public class BigestandSmallestNumberofGivenArray {

	public static void main(String[] args) {

		int num[] = { 33, 44, 22, 55, 66, 11, 88, 77 };

		int max = num[0];

		int min = num[0];

		for (int i = 0; i < num.length; i++) {

			if (num[i] > max) {

				 max=num[i];
			}

			if (num[i]<min) {

				 min=num[i];
			}

		}

		System.out.println("bigest number of array is:" + max);

		System.out.println("smallest number of array is:" + min);
	}

}
