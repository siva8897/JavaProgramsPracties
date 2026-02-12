package javaprograms3;

public class PaladramNumberornot {

	public static void main(String[] args) {
		
		int num=1223221;
		
		int orginal_num=num;
		
		int rev=0;
		
		while(num>0) {
			
			rev=rev*10+num%10;
			
			num=num/10;
		}
		
		
		if(orginal_num==rev) {
			
			System.out.println("give number is paladram:"+orginal_num);
			
		}

		
		else {
			
			System.out.println("give number is not paladram");
		}
	}

}
