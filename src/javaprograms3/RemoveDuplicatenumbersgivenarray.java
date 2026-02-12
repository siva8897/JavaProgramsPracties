package javaprograms3;

public class RemoveDuplicatenumbersgivenarray {

	public static void main(String[] args) {

		int num[] = { 38, 99, 33, 44, 33, 89, 45, 34, 99 };

		for (int i = 0; i < num.length; i++) {

			boolean unic = true;

			for (int j = 0; j < num.length; j++) {

				if (i != j && num[i] == num[j]) {

					unic = false;

					//System.out.println(num[i]);

				}

			}

			if (unic) {

				System.out.println(num[i]);
			}
		}
	}

}
