package javaprograms2;

public class revWords {

	public static void main(String[] args) {

		String name = "well come to java";

		// give me revWrods=java to come well

		String words[] = name.split(" ");

		for (int i = words.length - 1; i >= 0; i--) {

			System.out.print(words[i] + " ");
		}

	}

}
