package javaprograms8;

public class howtoSelectdayusingswithcase {

	public static void main(String[] args) {
		
		String day="Monday";
		
		switch(day) {
		
		case "Sunday":
			
			System.out.println("today is Sunday");
			break;
		
		
		case "Monday":
			
			System.out.println("today is monday");
			
			break;
			
		case "Tuesday":
			
			System.out.println("today is Tuesday");
			
			break;

			
		case "Wensday":
			
			System.out.println("today is wensday");
			
			break;
			
		case "Turesday":
			
			System.out.println("today is Turesday");
			break;
			
		case "Friday":
			
			System.out.println("today is Friday");
			
			break;
			
		case "Saturday":
			
			System.out.println("today is Saturday");
			
			
				
				default:{
					System.out.println("invalid day select");
				}
				
			}
	}

}
