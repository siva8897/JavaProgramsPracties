package javaprograms5;

public class PaladramNumberornot {

	public static void main(String[] args) {
		
		int num=1881;
		
		int rev=0;
		
		int orginal_num=num;
		
		while(num>0) {
			
			rev=rev*10+num%10;
			
			num=num/10;
		}
		
		if(orginal_num==rev) {
			
			System.out.println("give number is palaram"+orginal_num);
		}
		
		else {
			
			System.out.println("Give number is not palaram number");
		}

	}

}
