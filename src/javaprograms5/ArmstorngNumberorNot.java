package javaprograms5;

public class ArmstorngNumberorNot {

	public static void main(String[] args) {

		int num = 153;

		int orginal_num = num;

		int cumNum = 0;

		while (num > 0) {

			int remander = num % 10;

			cumNum = cumNum+remander * remander * remander;

			num = num / 10;
		}
		
		if(orginal_num==cumNum) {
			
			System.out.println("given number is ArmstorngNumber:"+orginal_num);
		}
		
		else {
			
			System.out.println("given number is not ArmstorngNumber");
		}

	}

}
