package javaprograms2;

public class printuniccharatergivenString {

	public static void main(String[] args) {

		String name = "wellcomejavaw";

		for (int i = 0; i < name.length(); i++) {

			boolean unic = true;

			for (int j = 0; j < name.length(); j++) {

				if (i != j && name.charAt(i) == name.charAt(j)) {

					unic = false;
				}
			}

			if (unic) {

				System.out.println("unic charaters is:" + name.charAt(i));
			}
		}

	}

}
