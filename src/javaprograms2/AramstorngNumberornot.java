package javaprograms2;

public class AramstorngNumberornot {

	public static void main(String[] args) {

		int num = 154;

		int orginal_Num = num;

		int cubNum = 0;

		while (num > 0) {

			int remander = num % 10;

			cubNum = cubNum + remander * remander * remander;

			num = num / 10;
		}

		if (orginal_Num == cubNum) {

			System.out.println("Given number is Aramstorng number:" + orginal_Num);
		}
		
		else {
			
			System.out.println("Given number is not aramstorng number");
		}

	}

}
