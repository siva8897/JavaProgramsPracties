package javaprograms6;

public class PaladramNumberorNot {

	public static void main(String[] args) {
		
		int num=1221;
		
		int orginal_num=num;
		
		int rev=0;
		
		
		while(num>0) {
			
		rev=rev*10+num%10; //0*10+1221 
			
			num=num/10; //1
		}

		
		if(rev==orginal_num) {
			
			System.out.println("Given number is palandram number:"+orginal_num);
			
		}
		
		else {
			
			System.out.println("not a paladram Number");
		}
	}

}
