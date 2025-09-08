package javaprograms1;

public class findnumberofvovelwsconsontes {

	public static void main(String[] args) {
		
		String name="wellcometojava";
		
		int Ocount=0;
		
		int Ccount=0;
	
		for(int i=0; i<name.length(); i++) {
			
			if(name.charAt(i)=='a' || name.charAt(i)=='e' || name.charAt(i)=='i' || name.charAt(i)=='o' || name.charAt(i)=='u') {
				
				
				Ocount++;
			}
			
			else if(name.charAt(i)>='a' && name.charAt(i)<='z') {
				
				Ccount++;
			}
		}
		
		System.out.println(Ocount);
		
		System.out.println(Ccount);
		
	}

	}


