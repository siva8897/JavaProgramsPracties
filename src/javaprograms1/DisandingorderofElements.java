package javaprograms1;

public class DisandingorderofElements {

	public static void main(String[] args) {

		int num[] = { 84, 82, 74, 24, 75, 44, 33, 23 };

		int temp;

		for (int i = 0; i < num.length; i++) {

			for (int j = i + 1; j < num.length; j++) {

				if (num[i] <= num[j]) {

					temp = num[i];
					
					num[i] = num[j];

					num[j] = temp;
				}
			}

			System.out.println("disandigorder of element:" + num[i]);
		}

	}

}
