package javaprograms1;

public class fabanicseriesofgivenNumber {

	public static void main(String[] args) {

		// 1,1,2,3,5,8

		int f = 0;

		int f1 = 1;

		int f2;

		System.out.println(f + " " + f1);

		for (int i = 1; i <= 10; i++) {

			f2 = f + f1;

			f = f1;

			f1 = f2;

			System.out.println("Fabanicseries of given number:" + f2);
		}

	}

}
