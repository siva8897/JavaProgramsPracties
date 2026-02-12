package javaprograms7;

import java.util.ArrayList;
import java.util.Arrays;

public class PrintduplicateelementgiveArray {

	public static void main(String[] args) {

		ArrayList<Integer> items = new ArrayList<Integer>(Arrays.asList(56, 42, 64,56, 55, 56, 44, 32, 42));

		/*for (int i = 0; i < items.size(); i++) {

			for (int j = i + 1; j < items.size(); j++) {  

				if (items.get(i).equals(items.get(j))) {

					System.out.println(items.get(i));
				}
			}
		}*/
		
		
		for(int i=0; i<items.size(); i++) {
			
		int count=0;
			
			for(int j=0; j<items.size(); j++) {
				
				if(items.get(i).equals(items.get(j))){
					
					count++;	
				}
			}
			if(count==1) {
				
				System.out.println(items.get(i));
			}
			
		}
	}

}
