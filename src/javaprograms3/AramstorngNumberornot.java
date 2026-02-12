package javaprograms3;

public class AramstorngNumberornot {

	public static void main(String[] args) {

		int num = 153;

		int orginal_num = num;

		int cumbedNum = 0;

		while (num > 0) {

			int remander = num % 10;

			cumbedNum = cumbedNum + remander * remander * remander;

			num = num / 10;
		}

		if (orginal_num == cumbedNum) {

			System.out.println("given number is Aramstorng Number:" + orginal_num);

		}

		else {

			System.out.println("give number is not Aramstorng number");
		}
	}

}
