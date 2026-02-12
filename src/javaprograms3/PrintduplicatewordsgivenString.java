package javaprograms3;

public class PrintduplicatewordsgivenString {

	public static void main(String[] args) {

		String name[] = { "siva", "Puneeth", "Rama", "Nehail", "siva", "Rama" };

		for (int i = 0; i <= name.length; i++) {

			boolean unic = true;

			for (int j = i+1; j <= name.length; j++) {

				if (i != j && name[i] == name[j]) {

					unic = false;

				}

			}

			if (unic) {

				System.out.println(name[i]);
				
			
			}
		}

	}

}
