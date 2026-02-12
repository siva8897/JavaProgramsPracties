package javaprograms4;

public class GivenArrayPrintununicEelements {

	public static void main(String[] args) {

		int num[] = { 23, 12, 98, 23, 87, 25, 12, 44 };

		for (int i = 0; i < num.length; i++) {

			boolean unic = true;

			for (int j = 0; j < num.length; j++) {

				if (i != j && num[i] == num[j]) {

					unic = false;
				}

			}

			if (!unic) {

				System.out.println("ununic elements are:" + num[i]);
			}
		}

	}

}
