package javaprograms1;

public class PaladramNumber {

	public static void main(String[] args) {
		
		int num=1221;
		
		int rev=0;
		
		int orgianl_num=num;
		
		
		while(num>0) {
			
			rev=rev*10+num%10;
			
			
			num=num/10;
		}
		
		
		if(orgianl_num==rev) {
			
			System.out.println("Given number is paladram:"+orgianl_num);
		}
		
		else {
			
			System.out.println("Given number is not paladram");
		}
		
		

	}

}
