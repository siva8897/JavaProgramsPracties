package javaprograms8;

public class AramstorngNumberornot {

	public static void main(String[] args) {

		int num = 153;

		int orginalNum = num;

		int cumbedNum = 0;

		while (num > 0) {

			int remander = num % 10;

			cumbedNum = cumbedNum + remander * remander * remander; // 0+27

			num = num / 10;

		}

		if (orginalNum == cumbedNum) {

			System.out.println("Given number is AramstringNumber:" + orginalNum);
		}

		else {

			System.out.println("Given number is not AramstorngNumber");
		}

	}

}
