package javaprograms4;

public class GivenNumberPalandramorNot {

	public static void main(String[] args) {

		int num = 1228221;

		int rev = 0;

		int orginal_Num = num;

		while (num > 0) {

			rev = rev * 10 + num % 10;

			num = num / 10;
		}

		if (rev == orginal_Num) {

			System.out.println("given number is paladram:" + orginal_Num);

		}

		else {

			System.out.println("Given number is not paladram");
		}

	}

}
