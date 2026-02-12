package javaprograms5;

public class finduniccharaters {

	public static void main(String[] args) {

		String name = "wellcometojava";

		for (int i = 0; i < name.length(); i++) {

			boolean unic = true;

			for (int j = 0; j < name.length(); j++) {

				if (i != j && name.charAt(i) == name.charAt(j)) {

					unic = false;
				}

			}

			if (unic) {

				System.out.println(name.charAt(i));

				break;
			}
		}

	}

}
