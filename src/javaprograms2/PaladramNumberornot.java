package javaprograms2;

public class PaladramNumberornot {

	public static void main(String[] args) {
		
		int num=1234;
		
		int rev=0;
		
		int orginal_num=num;
		
		while(num>0) {
			
			rev=rev*10+num%10;
			
			num=num/10;
		}
		
		if(orginal_num==rev) {
			
			System.out.println("Given number is paladram number");
		}
		
		else {
			
			System.out.println("Given number is not paladram number");
		}
	}

}
