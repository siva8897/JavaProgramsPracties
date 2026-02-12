package javaprograms8;

public class PaladramNumberornot {

	public static void main(String[] args) {
		
		int num=1221;
		
		int rev=0;
		
		int orginal_num=num;
		
		while(num>0) {
			
			rev=rev*10+num%10;
			
			num=num/10;
		}
	
		if(rev==orginal_num) {
			
			System.out.println("given number is Paladram number"+orginal_num);
		}
		
		else {
			
			System.out.println("given number is not palaram number");
		}

	}

}
