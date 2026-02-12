package javaprograms7;

import java.util.ArrayList;
import java.util.Arrays;

public class PrintOnlyunicElements {

	public static void main(String[] args) {
		
		
		ArrayList<Integer> items= new ArrayList<Integer>(Arrays.asList(98,45,56,48,59,33,27,44,45,48,56));
		
		
		for(int i=0; i<items.size(); i++) {
			
			int count=0;
			
			for(int j=0; j<items.size(); j++) {
				
				if(items.get(i).equals(items.get(j))) {
					
					count++;
				}
			}
			
			if(count==1) {
				
				System.out.println(items.get(i));
				
				
			}
		}
		

	}

}
